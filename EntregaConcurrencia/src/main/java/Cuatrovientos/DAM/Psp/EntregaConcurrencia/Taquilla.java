package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.concurrent.ThreadLocalRandom;

public class Taquilla implements Runnable {
	
	private int id;
	private int tickesDisponibles;
	private static long TIEMPOMINIMOVENDERENTRADA = 20000;
	private static long TIEMPOMAXIMOVENDERENTRADA = 30000;
	private boolean ticketsAgotados = false;
	private int clientesSinEntrada;
	private int clientesVerPelicula;
	private Cola colaClientes;
	private boolean peliculaEmpezada = false;
	private long tiempoInicio = System.currentTimeMillis();
	
	
	public Taquilla(int id, int ticketsDisponibles, Cola c) {
		this.id = id;
		this.tickesDisponibles = ticketsDisponibles;
		colaClientes = c;
	}
	
	private void atenderCliente() {
		colaClientes.sacarPrimeroEnCola();
		clientesVerPelicula++;
		tickesDisponibles--;
	}
	
	@Override
	public void run() {
		while(!ticketsAgotados || !peliculaEmpezada) {
			if (tickesDisponibles == 0) {
				ticketsAgotados = true;
				break;
			}
			
			if ((System.currentTimeMillis() - tiempoInicio) == 180000) {
				peliculaEmpezada = true;
				break;
			}
			
			atenderCliente();
			try {
				Thread.sleep(ThreadLocalRandom.current().nextLong(TIEMPOMINIMOVENDERENTRADA,TIEMPOMAXIMOVENDERENTRADA + 1));
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
				
		
	}

}
