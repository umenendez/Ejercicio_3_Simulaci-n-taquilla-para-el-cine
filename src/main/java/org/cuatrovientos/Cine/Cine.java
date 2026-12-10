package org.cuatrovientos.Cine;

import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.List;



public class Cine {
		
	public static void main(String[] args) {
    	
    		boolean taquillasAbiertas = true;
    		int asientos = Configuracion.ASIENTOS;

        System.out.println("Abre el cine!");
        
        List<Taquilla> taquillas = new ArrayList<Taquilla>();
		List<Thread> hilos = new ArrayList<Thread>();
		ColaTaquilla colaTaquilla = new ColaTaquilla(1);
		
	
		//SE CREA LA COLA
		Thread hilo = new Thread(colaTaquilla);
		hilos.add(hilo);

		hilo.start();

		System.out.println("¡La cola " + colaTaquilla.getId() + " ha abierto! Daos prisa porque en 30 minutos cerramos.");
        
		
        //SE CREAN LAS TAQUILLAS
        for (int i = 1; i <= Configuracion.NUM_TAQUILLAS; i++) {

			Taquilla taquilla = new Taquilla(i, colaTaquilla, taquillasAbiertas);
			taquilla.setId(i);

			taquillas.add(taquilla);

			Thread hiloTaquilla = new Thread(taquilla);
			hilos.add(hiloTaquilla);

			hiloTaquilla.start();

			System.out.println("¡Taquilla " + taquilla.getId() + " ha abierto! Daos prisa porque en 30 minutos cerramos.");
		}
        
        


    }
    
}
