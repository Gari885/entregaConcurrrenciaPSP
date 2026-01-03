package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Cine {

	public static void main(String[] args) {
		
		final int ASIENTOS_TOTALES = 200;
		AtomicInteger entradasDisponibles = new AtomicInteger(ASIENTOS_TOTALES);

		GestorColas gestorColas = new GestorColas(4);
		gestorColas.crearColas();


		long tiempoSimulacion = 180000;
		
		System.out.println("--- INICIO DE LA SIMULACIÓN DE CINE ANTIGUO ---");
        System.out.println("Asientos disponibles: " + ASIENTOS_TOTALES);
        
       
        GeneradorCliente generadorRunnable = new GeneradorCliente(gestorColas, 3000, 10, 15);
        Thread hiloGenerador = new Thread(generadorRunnable);

        Taquilla t1Runnable = new Taquilla(gestorColas, 1, entradasDisponibles, tiempoSimulacion);
        Taquilla t2Runnable = new Taquilla(gestorColas, 2, entradasDisponibles, tiempoSimulacion);
        
        Thread hiloTaquilla1 = new Thread(t1Runnable);
        Thread hiloTaquilla2 = new Thread(t2Runnable);
        
        hiloGenerador.start();
        hiloTaquilla1.start();
        hiloTaquilla2.start();
        
        try {
			hiloTaquilla1.join();
			hiloTaquilla2.join();
			System.out.println("\n--- LAS TAQUILLAS HAN CERRADO ---");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        generadorRunnable.detenerGeneracion();
        
        int ventasT1 = t1Runnable.getEntradasVendidas();
        int ventasT2 = t2Runnable.getEntradasVendidas();
        int ventasTotales = ventasT1 + ventasT2;
        int genteSinEntrada = gestorColas.getNumeroColas();
        
        System.out.println("\n--- ESTADÍSTICAS FINALES ---");
        System.out.println("Entradas vendidas Taquilla 1: " + ventasT1);
        System.out.println("Entradas vendidas Taquilla 2: " + ventasT2);
        System.out.println("TOTAL CLIENTES CON ENTRADA: " + ventasTotales);
        System.out.println("TOTAL CLIENTES QUE SE QUEDARON EN LA COLA: " + genteSinEntrada);
        
        if(entradasDisponibles.get() == 0) {
            System.out.println("Estado: SOLD OUT (Todo vendido)");
        } else {
            System.out.println("Estado: Quedaron " + entradasDisponibles.get() + " asientos libres.");
        }

		
		

		
		
	}

}
