
package org.cuatrovientos.Cine;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class ColaTaquilla implements Runnable {

	private ControlCine controlCine;
	private ArrayList<Cliente> clientes;
	private Semaphore semaforo;
	private Integer contadorClientes;
	private int id;

	public ColaTaquilla(int id, ControlCine controlCine) {
		clientes = new ArrayList<>();
		semaforo = new Semaphore(1);
		contadorClientes = 0;
		this.id = id;
		this.controlCine = controlCine;
	}

	public Integer getContadorClientes() {
		return contadorClientes;
	}

	public void setContadorClientes(Integer contadorClientes) {
		this.contadorClientes = contadorClientes;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void añadirCliente(Cliente cliente) {
		try {
			semaforo.acquire();
			try {
				clientes.add(cliente);
			} finally {
				semaforo.release();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	public Cliente siguienteCliente() {
		try {
			semaforo.acquire();
			try {
				if (!clientes.isEmpty()) {
					return clientes.remove(0);
				}
				return null;
			} finally {
				semaforo.release();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return null;
		}
	}

	public int getNumeroClientes() {
		try {
			semaforo.acquire();
			try {
				return clientes.size();
			} finally {
				semaforo.release();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			return 0;
		}
	}

	@Override
	public void run() {

		System.out.println("¡La cola " + this.getId() + " ha abierto! Daos prisa porque en 30 minutos cerramos.");

		Random random = new Random();

		while (controlCine.estaAbierto()) {

			int cantidadClientes = random
					.nextInt(Configuracion.CLIENTES_MINUTO_MAX - Configuracion.CLIENTES_MINUTO_MIN + 1)
					+ Configuracion.CLIENTES_MINUTO_MIN;

			for (int i = 0; i < cantidadClientes; i++) {

				if (!controlCine.estaAbierto()) {
					break;
				}

				try {
					Thread.sleep((long) (Configuracion.TIEMPO_ENTRE_CLIENTES * 1000 / cantidadClientes));
				} catch (InterruptedException e) {
					Thread.currentThread().interrupt();
					return;
				}

				// Comprobar de nuevo después de la espera
				if (!controlCine.estaAbierto()) {
					break;
				}

				contadorClientes++;

				añadirCliente(new Cliente(contadorClientes));

				System.out.println("¡Hola! Soy cliente " + contadorClientes + ", quiero una entrada.");
			}

			if (!controlCine.estaAbierto()) {
				break;
			}

			System.out.println("¡Ha llegado una cuadrilla de " + cantidadClientes + " clientes en este minuto!");

			int esperando = getNumeroClientes();

			if (esperando > 5) {
				System.out.println("¡¡¡Hay " + esperando + " clientes esperando, igual hay que poner más taquillas!!!");
			}
		}

		System.out.println("La cola " + id + " ha cerrado.");
	}
}
