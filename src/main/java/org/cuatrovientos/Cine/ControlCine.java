
package org.cuatrovientos.Cine;

public class ControlCine {

	private volatile boolean abierto = true;
	private int entradasVendidas = 0;
	private final int aforo;

	public ControlCine(int aforo) {
		this.aforo = aforo;
	}

	public synchronized boolean reservarEntrada() {

		if (!abierto || entradasVendidas >= aforo) {
			return false;
		}

		entradasVendidas++;

		System.out.println("Entradas vendidas: " + entradasVendidas + "/" + aforo);

		if (entradasVendidas == aforo) {
			abierto = false;
			System.out.println("¡AFORO COMPLETO! Se cierran las taquillas.");
		}

		return true;
	}

	public boolean estaAbierto() {
		return abierto;
	}

	public void cerrarPorTiempo() {
		if (abierto) {
			abierto = false;
			System.out.println("¡Han pasado los 30 minutos! El cine cierra.");
		}
	}

	public int getEntradasVendidas() {
		return entradasVendidas;
	}
}
