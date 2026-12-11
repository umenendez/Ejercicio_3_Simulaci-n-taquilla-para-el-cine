
package org.cuatrovientos.Cine;

public class Configuracion {
	//ACELERACIÓN 0.5 = X2, 0.1 = X10...
    public static final double ACELERACION = 1;

    public static final int ASIENTOS = 200;

    public static final int NUM_TAQUILLAS = 2;
    public static final int NUM_COLAS = 4;
    public static final int MAX_CLIENTES_COLA = 10;

    public static final double TIEMPO_MIN_VENTA = 20 * ACELERACION;
    public static final double TIEMPO_MAX_VENTA = 30 * ACELERACION;

    public static final int CLIENTES_MINUTO_MIN = 10;
    public static final int CLIENTES_MINUTO_MAX = 15;

    public static final double TIEMPO_ENTRE_CLIENTES = 15 * ACELERACION;
    public static final double TIEMPO_APERTURA = 30 * ACELERACION;
    
    
}
