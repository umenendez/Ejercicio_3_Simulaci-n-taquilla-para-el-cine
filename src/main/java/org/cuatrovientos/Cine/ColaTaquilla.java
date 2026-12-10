
package org.cuatrovientos.Cine;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class ColaTaquilla implements Runnable {

    private ArrayList<Cliente> clientes;
    private Semaphore semaforo;

    public ColaTaquilla() {
        clientes = new ArrayList<>();
        semaforo = new Semaphore(1);
    }

    public void añadirCliente(Cliente cliente) {
        try {
            semaforo.acquire();
            clientes.add(cliente);
            semaforo.release();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public Cliente siguienteCliente() {
        try {
            semaforo.acquire();

            Cliente cliente = null;

            if (!clientes.isEmpty()) {
                cliente = clientes.remove(0);
            }

            semaforo.release();

            return cliente;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        }
    }

    public int getNumeroClientes() {
        return clientes.size();
    }

    @Override
    public void run() {
        
    }
}
