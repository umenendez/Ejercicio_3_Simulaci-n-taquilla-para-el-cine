package org.cuatrovientos.Cine;

import java.security.PrivateKey;
import java.util.ArrayList;
import java.util.List;



public class Cine {
		
	public static void main(String[] args) {
    	
    		boolean taquillasAbiertas = true;
    		int asientos = Configuracion.ASIENTOS;

        System.out.println("¡Abre el cine!");
        //SE CREA EL CONTROLADOR
        ControlCine controlCine =new ControlCine(Configuracion.ASIENTOS);
        
        List<Taquilla> taquillas = new ArrayList<Taquilla>();
		List<Thread> hilos = new ArrayList<Thread>();
		ColaTaquilla colaTaquilla = new ColaTaquilla(1, controlCine);
		
	
		//SE CREAN LAS COLAS
		Thread hilo = new Thread(colaTaquilla);
		hilos.add(hilo);

		hilo.start();
		
		for (int i = 1; i <= Configuracion.NUM_COLAS; i++) {

		    Taquilla taquilla =
		            new Taquilla(i, colaTaquilla, controlCine);

		    Thread hiloTaquilla = new Thread(taquilla);

		    hilos.add(hiloTaquilla);
		    hiloTaquilla.start();
		}
        
		
        //SE CREAN LAS TAQUILLAS
		for (int i = 1; i <= Configuracion.NUM_TAQUILLAS; i++) {

		    Taquilla taquilla =
		            new Taquilla(i, colaTaquilla, controlCine);

		    Thread hiloTaquilla = new Thread(taquilla);

		    hilos.add(hiloTaquilla);
		    hiloTaquilla.start();
		}
		
		try {

		    Thread.sleep((long) (Configuracion.TIEMPO_APERTURA * 60_000L));

		} catch (InterruptedException e) {

		    Thread.currentThread().interrupt();
		}

		controlCine.cerrarPorTiempo();
        
        


    }
    
}
