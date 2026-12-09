
package org.cuatrovientos.Cine;

import java.util.ArrayList;

public class ColaTaquilla {

    private ArrayList<Cliente> clientes;

    public ColaTaquilla() {
        clientes = new ArrayList<>();
    }

    public void añadirCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public Cliente siguienteCliente() {
        if (clientes.isEmpty()) {
            return null;
        }

        return clientes.remove(0);
    }

    public int getNumeroClientes() {
        return clientes.size();
    }
}
