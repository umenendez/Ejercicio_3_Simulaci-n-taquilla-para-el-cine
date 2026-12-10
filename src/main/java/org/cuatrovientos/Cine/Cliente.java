
package org.cuatrovientos.Cine;

public class Cliente {

    private int id;

    public Cliente(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Cliente " + id;
    }
    
  
}
