
package org.cuatrovientos.Cine;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class ColaTaquilla implements Runnable {

	private ControlCine controlCine;
	private ArrayList<ArrayList<Cliente>> colas;
	private Semaphore semaforo;
	private Integer contadorClientes;
	private int id;

	public ColaTaquilla(int id, ControlCine controlCine) {
	    colas = new ArrayList<>();

	    for (int i = 0; i < Configuracion.NUM_COLAS; i++) {
	        colas.add(new ArrayList<Cliente>());
	    }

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

	public boolean añadirCliente(Cliente cliente) {
	    try {
	        semaforo.acquire();

	        try {
	            Random random = new Random();

	            for (int i = 0; i < colas.size(); i++) {
	                int numero = random.nextInt(colas.size());

	                if (colas.get(numero).size()< Configuracion.MAX_CLIENTES_COLA) {

	                    colas.get(numero).add(cliente);

	                    System.out.println(cliente + " entra en la cola "
	                            + (numero + 1));

	                    return true;
	                }
	            }

	            return false;

	        } finally {
	            semaforo.release();
	        }

	    } catch (InterruptedException e) {
	        Thread.currentThread().interrupt();
	        return false;
	    }
	}

	public Cliente siguienteCliente(int numeroCola) {
	    try {
	        semaforo.acquire();

	        try {
	            if (!colas.get(numeroCola).isEmpty()) {
	                return colas.get(numeroCola).remove(0);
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
	            int total = 0;

	            for (int i = 0; i < colas.size(); i++) {
	                total += colas.get(i).size();
	            }

	            return total;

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
