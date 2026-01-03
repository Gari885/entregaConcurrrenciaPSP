package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Cine {
	
	
	private static final int ASIENTOS_TOTALES = 200;
    private static final int NUMERO_COLAS = 4;
    private static final int MAX_PERSONAS_POR_COLA = 10;
    
    private static final long TIEMPO_SIMULACION = 180000;
    private static final long TIEMPO_ESPERA_GENERADOR = 3000;
    
    private static final int CLIENTES_MIN = 10;
    private static final int CLIENTES_MAX = 15;
    
    // Configuración de Taquillas (si la taquilla lo aceptara en el constructor)
    private static final int TIEMPO_VENTA_MIN = 2000; 
    private static final int TIEMPO_VENTA_MAX = 4000;
    
    
public static void main(String[] args) {
        
        System.out.println("--- INICIO DE CONFIGURACIÓN ---");
        // Aquí usamos las constantes estáticas definidas arriba
        AtomicInteger entradasDisponibles = new AtomicInteger(ASIENTOS_TOTALES);

        // Pasamos la configuración al constructor
        GestorColas gestorColas = new GestorColas(NUMERO_COLAS, MAX_PERSONAS_POR_COLA);
        // gestorColas.crearColas(); -> Si ya lo metiste en el constructor, esta línea sobra.

        System.out.println("--- INICIO DE LA SIMULACIÓN DE CINE ANTIGUO ---");
        System.out.println("Asientos disponibles: " + ASIENTOS_TOTALES);
        
        // Usamos las constantes para crear el generador
        GeneradorCliente generadorRunnable = new GeneradorCliente(gestorColas, TIEMPO_ESPERA_GENERADOR, CLIENTES_MIN, CLIENTES_MAX);
        Thread hiloGenerador = new Thread(generadorRunnable);

        // Usamos las constantes para las taquillas
        // Nota: He asumido que actualizaste el constructor de Taquilla para recibir min/max tiempo venta
        Taquilla t1Runnable = new Taquilla(gestorColas, 1, entradasDisponibles, TIEMPO_SIMULACION); 
        Taquilla t2Runnable = new Taquilla(gestorColas, 2, entradasDisponibles, TIEMPO_SIMULACION);
        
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
            e.printStackTrace();
        }
        
        generadorRunnable.detenerGeneracion();
        
        // CÁLCULO DE ESTADÍSTICAS
        int ventasT1 = t1Runnable.getEntradasVendidas();
        int ventasT2 = t2Runnable.getEntradasVendidas();
        int ventasTotales = ventasT1 + ventasT2;
        
        // OJO: Aquí tenías un pequeño error lógico en tu código pegado:
        // gestorColas.getNumeroColas() te dice "4" (el número de filas), no la gente que hay dentro.
        // Necesitas un método en GestorColas que sume la gente de todas las colas.
        int genteSinEntrada = gestorColas.calcularGenteRestante(); 
        
        System.out.println("\n--- ESTADÍSTICAS FINALES ---");
        System.out.println("Entradas vendidas Taquilla 1: " + ventasT1);
        System.out.println("Entradas vendidas Taquilla 2: " + ventasT2);
        System.out.println("TOTAL CLIENTES CON ENTRADA: " + ventasTotales);
        System.out.println("TOTAL CLIENTES QUE SE QUEDARON EN LA COLA: " + genteSinEntrada);
        
        if(entradasDisponibles.get() <= 0) {
            System.out.println("Estado: SOLD OUT (Todo vendido)");
        } else {
            System.out.println("Estado: Quedaron " + entradasDisponibles.get() + " asientos libres.");
        }
    }
}
