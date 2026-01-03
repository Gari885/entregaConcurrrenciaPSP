package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.ArrayList;
import java.util.List;

public class Cola {
	private List<Cliente> clientes = new ArrayList<Cliente>();
	private boolean colaLlena = false;
	
	public Cola () {
	}
	
	public int getTamañoColaActual() {
		return clientes.size();
	}
	
	public boolean getColaLlena() {
		return colaLlena;
	}
	
	public synchronized void anyadirACola(Cliente c) {
		if (clientes.size() < 10) {
			clientes.add(c);
			notifyAll();
		}
	}
	
	public synchronized Cliente sacarPrimeroEnCola() {
		while (clientes.isEmpty()) { 
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } 
        
        Cliente devolver = clientes.get(0);
        clientes.remove(0);
        return devolver;
	}

}
