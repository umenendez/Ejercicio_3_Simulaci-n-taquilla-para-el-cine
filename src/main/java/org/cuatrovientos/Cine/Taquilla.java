package org.cuatrovientos.Cine;

import java.util.Random;



public class Taquilla implements Runnable {
	
	private int id;
	private ColaTaquilla colaTaquilla;
	private boolean taquillasAbiertas = true;
	
	
	public Taquilla(int id, ColaTaquilla colaTaquilla, boolean taquillasAbiertas) {
		super();
		this.id = id;
		this.colaTaquilla = colaTaquilla;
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
		
		System.out.println("Taquilla "+ this.id + " ha vendido una entrada al Cliente " + cliente.getId() + ".");
	}
	
	@Override
	public void run() {
		System.out.println("¡Taquilla " + this.getId() + " ha abierto! Daos prisa porque en 30 minutos cerramos.");
		while (taquillasAbiertas == true) {
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			Cliente cliente = null;
			cliente = colaTaquilla.siguienteCliente();
			if (cliente != null) {
				VenderEntrada(cliente);
			}
			
		}
		
	}
	
	

}
