package org.cuatrovientos.Cine;



public class Taquilla implements Runnable {
	
	private int id;
	private ColaTaquilla colaImpresion;
	
	
	public Taquilla(int id, ColaTaquilla colaImpresion) {
		super();
		this.id = id;
		this.colaImpresion = colaImpresion;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	private void VenderEntrada() {
		
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		
	}
	
	

}
