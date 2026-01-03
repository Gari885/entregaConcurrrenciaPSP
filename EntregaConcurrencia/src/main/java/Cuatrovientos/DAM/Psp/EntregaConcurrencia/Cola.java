package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.ArrayList;
import java.util.List;

public class Cola {
    

    private final List<Cliente> clientes = new ArrayList<>();
    

    private final int capacidadMaxima; 
    

    private static final int PRIMER_CLIENTE = 0;
	
    public Cola(int capacidadMaxima) {
    	this.capacidadMaxima = capacidadMaxima;
    }
	
    public int getTamañoColaActual() {
        return clientes.size();
    }
	
    public boolean getColaLlena() {
        return clientes.size() >= capacidadMaxima;
    }
	
    public void anyadirACola(Cliente c) {
        clientes.add(c);
    }
	
    public Cliente sacarPrimeroEnCola() {
        if (!clientes.isEmpty()) { 
            Cliente devolver = clientes.get(PRIMER_CLIENTE);
            clientes.remove(PRIMER_CLIENTE); 
            return devolver;
        } 
        return null; 
    }
}
