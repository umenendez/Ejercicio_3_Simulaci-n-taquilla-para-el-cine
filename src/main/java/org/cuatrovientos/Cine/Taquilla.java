package org.cuatrovientos.Cine;

import java.util.Random;

public class Taquilla implements Runnable {

	private int id;
	private ColaTaquilla colaTaquilla;
	private ControlCine controlCine;

	public Taquilla(int id, ColaTaquilla colaTaquilla, ControlCine controlCine) {

		this.id = id;
		this.colaTaquilla = colaTaquilla;
		this.controlCine = controlCine;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	private void VenderEntrada(Cliente cliente) {
		Random random = new Random();
		int tiempo = random.nextInt(Configuracion.TIEMPO_MAX_VENTA - Configuracion.TIEMPO_MIN_VENTA + 1)
				+ Configuracion.TIEMPO_MIN_VENTA;
		try {
			Thread.sleep(tiempo * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		System.out.println("Taquilla " + this.id + " ha vendido una entrada al Cliente " + cliente.getId() + ".");
	}

	@Override
	public void run() {

	    System.out.println("¡Taquilla " + id + " abierta!");

	    while (controlCine.estaAbierto()) {

	        try {
	            Thread.sleep(500);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	            return;
	        }

	        Cliente cliente = colaTaquilla.siguienteCliente();

	        if (cliente != null) {

	            if (controlCine.reservarEntrada()) {
	                VenderEntrada(cliente);
	            }
	        }
	    }

	    System.out.println("Taquilla " + id + " cerrada.");
	}

}
