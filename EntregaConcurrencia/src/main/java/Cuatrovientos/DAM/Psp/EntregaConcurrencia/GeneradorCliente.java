package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.concurrent.ThreadLocalRandom;

public class GeneradorCliente implements Runnable {

	private GestorColas gestorColas;
	private volatile boolean peliculaEmpezada = false; 
    
	private final long tiempoEspera;
    private final int minClientes;
    private final int maxClientes;
	private final int numeroColas;
	private int idCliente = 1;

	public GeneradorCliente(GestorColas gestorColas, long tiempoEspera, int min, int max) {
        this.gestorColas = gestorColas;
        this.tiempoEspera = tiempoEspera;
        this.minClientes = min;
        this.maxClientes = max;
        numeroColas = gestorColas.getNumeroColas();
    }
	
	
	@Override
	public void run() {
		while (!peliculaEmpezada) {
            generarClientes();
            try {
                Thread.sleep(tiempoEspera);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); 
                System.out.println("Generador interrumpido");
            }
        }
	}
	
	
	public void generarClientes() {
		
		int numeroDeNuevosClientes = ThreadLocalRandom.current().nextInt(minClientes, maxClientes + 1);
        System.out.println("--- LLEGAN " + numeroDeNuevosClientes + " CLIENTES NUEVOS ---");
        
		for (int i = 0;i<numeroDeNuevosClientes;i++) {
			Cliente cliente = new Cliente(idCliente);
			int colaRandom = ThreadLocalRandom.current().nextInt(0, numeroColas);
			gestorColas.anyadirClienteACola(cliente,colaRandom);
			idCliente++;
		}
	}
	
	
	public void detenerGeneracion() {
        this.peliculaEmpezada = true;
    }
}
