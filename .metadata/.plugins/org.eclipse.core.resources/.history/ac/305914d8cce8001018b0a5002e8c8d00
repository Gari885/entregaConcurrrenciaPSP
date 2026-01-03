package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.ArrayList;
import java.util.List;

public class Cola {
    // Inicializamos la lista directamente
    private List<Cliente> clientes = new ArrayList<Cliente>();
    private final int CAPACIDAD_MAXIMA = 10; // Definimos el límite aquí
	
    public Cola() {
    }
	
    public int getTamañoColaActual() {
        return clientes.size();
    }
	
    // CORREGIDO: Calculamos dinámicamente si está llena
    public boolean getColaLlena() {
        return clientes.size() >= CAPACIDAD_MAXIMA;
    }
	
    // CORREGIDO: Quitamos notifyAll() y comprobaciones extrañas
    // El Gestor ya ha comprobado si cabía antes de llamar a este método
    public void anyadirACola(Cliente c) {
        clientes.add(c);
    }
	
    // CORREGIDO: Quitamos el wait(). Si está vacía devolvemos null.
    // El Gestor es quien decidirá si dormir o buscar en otra cola.
    public Cliente sacarPrimeroEnCola() {
        if (!clientes.isEmpty()) { 
            Cliente devolver = clientes.get(0);
            clientes.remove(0);
            return devolver;
        } 
        return null; // Si está vacía devolvemos null
    }
}
