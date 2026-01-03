package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.concurrent.ThreadLocalRandom;

public class GeneradorCliente implements Runnable {

	private Cola colaClientes;
	private volatile boolean peliculaEmpezada = false; 
    
    private long tiempoEspera;
    private int minClientes;
    private int maxClientes;
	private int idCliente = 1;

	public GeneradorCliente(Cola cola, long tiempoEspera, int min, int max) {
        this.colaClientes = cola;
        this.tiempoEspera = tiempoEspera;
        this.minClientes = min;
        this.maxClientes = max;
    }
	
	
	@Override
	public void run() {
		while (!peliculaEmpezada) {
            generarClientes();
            try {
                Thread.sleep(tiempoEspera);
            } catch (InterruptedException e) {
                // Si me interrumpen mientras duermo, salgo del bucle
                Thread.currentThread().interrupt(); 
                System.out.println("Generador interrumpido");
            }
        }
	}
	
	
	public void generarClientes() {
		
		int numeroDeNuevosClientes = ThreadLocalRandom.current().nextInt(minClientes, maxClientes + 1);
        System.out.println("--- LLEGAN " + numeroDeNuevosClientes + " CLIENTES NUEVOS ---");
        
		for (int i = 0;i<numeroDeNuevosClientes;i++) {
			colaClientes.anyadirACola(new Cliente(idCliente));
			idCliente++;
		}
	}
	
	
	public void detenerGeneracion() {
        this.peliculaEmpezada = true;
    }
}
