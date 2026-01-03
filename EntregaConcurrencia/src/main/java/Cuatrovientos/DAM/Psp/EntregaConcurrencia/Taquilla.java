package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class Taquilla implements Runnable {
	
	private int id;
	private AtomicInteger tickesDisponibles;
	
	private GestorColas gestorColas;

	
	private static long TIEMPO_MIN_VENTA = 2000;
	private static long TIEMPO_MAX_VENTA = 3000;
	private static final int TICKETS_MINIMOS = 0;
	private final long tiempoCierre;

	private int entradasVendidas = 0;
	
	
	public Taquilla(GestorColas gestorColas,int id, AtomicInteger ticketsDisponibles, long tiempoDuracionSimulacion) {
		this.id = id;
		this.tickesDisponibles = ticketsDisponibles;
		this.gestorColas = gestorColas;
		tiempoCierre = System.currentTimeMillis() + tiempoDuracionSimulacion;
	}
	

	
	@Override
	public void run() {
		while(tickesDisponibles.get() > TICKETS_MINIMOS && System.currentTimeMillis() < tiempoCierre) {
			
			int colaRandom = ThreadLocalRandom.current().nextInt(0, gestorColas.getNumeroColas());
				
			
			Cliente cliente = gestorColas.recojerClienteDeCola(colaRandom);
			
			if (cliente != null) {
				int entradaActual = tickesDisponibles.decrementAndGet();
				if (entradaActual > 0) {
					procesarVenta(cliente);
				}else {
					System.out.println("Taquilla " + id + ": Se acabaron las entradas justo ahora.");
                    break;
				}
			}

			
		}
		System.out.println("Taquilla " + id + " cerrando. Ventas totales: " + entradasVendidas);
	}



	private void procesarVenta(Cliente c) {
		try {
			long tiempoVenta = ThreadLocalRandom.current().nextLong(TIEMPO_MIN_VENTA , TIEMPO_MAX_VENTA + 1);
			Thread.sleep(tiempoVenta);
			c.setTieneEntrada(true);
			entradasVendidas++;
			System.out.println("Taquilla " + id + " vendió entrada a Cliente " + c.getId() + 
                    " (Quedan: " + tickesDisponibles.get() + ")");
			
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
	
	public int getEntradasVendidas() {
		return entradasVendidas;
	}

}
