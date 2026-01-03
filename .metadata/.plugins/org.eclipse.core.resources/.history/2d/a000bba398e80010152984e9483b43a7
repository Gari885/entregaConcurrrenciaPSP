package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.ArrayList;
import java.util.List;

public class Cola {
	private List<Cliente> clientes = new ArrayList<Cliente>();
	
	public Cola () {
	}
	
	public int tamañoCola() {
		return clientes.size();
	}
	
	public synchronized void anyadirACola(Cliente c) {
		clientes.add(c);
		notifyAll();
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
	
	public void sacarEstadisticas() {
		
	}
}
