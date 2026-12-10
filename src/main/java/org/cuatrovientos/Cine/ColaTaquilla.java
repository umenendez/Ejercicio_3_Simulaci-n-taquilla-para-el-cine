
package org.cuatrovientos.Cine;

import java.io.ObjectInputFilter.Config;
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
			clientes.add(cliente);
			semaforo.release();

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	public Cliente siguienteCliente() {

	    try {
	        semaforo.acquire();

	        try {
	            Cliente cliente = null;

	            if (!clientes.isEmpty()) {
	                cliente = clientes.remove(0);
	            }

	            return cliente;

	        } finally {
	            semaforo.release();
	        }

	    } catch (InterruptedException e) {
	        Thread.currentThread().interrupt();
	        return null;
	    }
	}

	public int getNumeroClientes() {
		return clientes.size();
	}

	@Override
	public void run() {
		System.out.println("¡La cola " + this.getId() + " ha abierto! Daos prisa porque en 30 minutos cerramos.");
		while (controlCine.estaAbierto()) {
			
			try {
				Thread.sleep((long) (Configuracion.TIEMPO_ENTRE_CLIENTES * 1000));
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			Random random = new Random();
			int cantidadClientes = random
					.nextInt(Configuracion.CLIENTES_MINUTO_MAX - Configuracion.CLIENTES_MINUTO_MIN + 1)
					+ Configuracion.CLIENTES_MINUTO_MIN;
			for (int i = 0; i < cantidadClientes; i++) {
				contadorClientes++;
				añadirCliente(new Cliente(contadorClientes));
			}
			System.out.println("¡Ha llegado una cuadrilla de " + cantidadClientes + " clientes!");
			if (clientes.size() > 5) {
				System.out.println("¡¡¡Hay " + clientes.size() + " clientes esperando, igual hay que poner más taquillas!!!");
			}
		}

	}
}
