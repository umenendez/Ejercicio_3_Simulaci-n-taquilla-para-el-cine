package org.cuatrovientos.Cine;

import java.util.ArrayList;
import java.util.List;



public class Cine {
	public boolean estadoCine = true;
	public int asientos = Configuracion.ASIENTOS;
    public static void main(String[] args) {
        System.out.println("Abre el cine!");
        
        List<Taquilla> taquillas = new ArrayList<Taquilla>();
		List<Thread> hilos = new ArrayList<Thread>();
		ColaTaquilla colaTaquilla = new ColaTaquilla();
        
        for (int i = 1; i <= Configuracion.NUM_TAQUILLAS; i++) {

			Taquilla taquilla = new Taquilla(i, colaTaquilla);
			taquilla.setId(i);

			taquillas.add(taquilla);

			Thread hilo = new Thread(taquilla);
			hilos.add(hilo);

			hilo.start();

			System.out.println("¡Taquilla " + taquilla.getId() + " ha abierto! Daos prisa porque en 30 minutos cerramos.");
		}
    }
}
