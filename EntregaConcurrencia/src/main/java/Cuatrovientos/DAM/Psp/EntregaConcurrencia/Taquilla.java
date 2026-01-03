package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class Taquilla implements Runnable {
	
	private int id;
	private AtomicInteger tickesDisponibles;
	
	private Cola colaClientes;

	
	private static long TIEMPO_MIN_VENTA = 20000;
	private static long TIEMPO_MAX_VENTA = 30000;
	private long tiempoCierre;

	private int entradasVendidas = 0;
	
	
	public Taquilla(int id, AtomicInteger ticketsDisponibles, Cola c, long tiempoDuracionSimulacion) {
		this.id = id;
		this.tickesDisponibles = ticketsDisponibles;
		colaClientes = c;
		tiempoCierre = System.currentTimeMillis() + tiempoDuracionSimulacion;
	}
	

	
	@Override
	public void run() {
		while(tickesDisponibles.get() > 0 && System.currentTimeMillis() < tiempoCierre) {
			
			Cliente cliente = colaClientes.sacarPrimeroEnCola();
			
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
