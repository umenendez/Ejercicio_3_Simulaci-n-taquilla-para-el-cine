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
		// ESTA PARTE SE HA COMPLICADO UN POCO PORQUE HE CAMBIADO LOS TIEMPOS DEL CONFIG
		// A DOUBLE
		Random random = new Random();
		long tiempo = (long) (Configuracion.TIEMPO_MIN_VENTA
				+ (long) (Math.random() * (Configuracion.TIEMPO_MAX_VENTA - Configuracion.TIEMPO_MIN_VENTA + 1)));

		try {
			Thread.sleep(tiempo * 1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("Taquilla " + this.id + " ha vendido una entrada al Cliente " + cliente.getId() + ".");
	}

	@Override
	public void run() {

		System.out.println("¡Taquilla " + id + " abierta!");

		while (controlCine.estaAbierto()) {

			try {
				Thread.sleep((long) (500 * Configuracion.ACELERACION));
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}

			Random random = new Random();

			int numeroCola = random.nextInt(Configuracion.NUM_COLAS);

			Cliente cliente = colaTaquilla.siguienteCliente(numeroCola);
			
			if (cliente != null) {

				if (controlCine.reservarEntrada()) {
					VenderEntrada(cliente);
				}
			}
		}

		System.out.println("Taquilla " + id + " cerrada.");
	}

}
