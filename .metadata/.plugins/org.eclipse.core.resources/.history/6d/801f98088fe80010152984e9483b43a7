package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

public class Taquilla implements Runnable {
	
	private int id;
	private int tickesDisponibles;
	private static long TIEMPOMINIMOVENDERENTRADA = 20000;
	private static long TIEMPOMAXIMOVENDERENTRADA = 30000;
	private boolean ticketsAgotados = false;
	
	public Taquilla(int id, int ticketsDisponibles) {
		this.id = id;
		this.tickesDisponibles = ticketsDisponibles;
	}
	@Override
	public void run() {
		while(!ticketsAgotados) {
			if (tickesDisponibles == 0) {
				ticketsAgotados = true;
			}
			
		}
	}

}
