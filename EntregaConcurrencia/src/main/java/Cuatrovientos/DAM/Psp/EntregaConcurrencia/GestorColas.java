package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.ArrayList;
import java.util.List;

public class GestorColas {
	private final int numeroColas;
	private final int personasMaxCola;
	private final List<Cola> colas = new ArrayList<Cola>();
	
	public GestorColas(int numeroColas, int personasMaxCola) {
		this.numeroColas = numeroColas;
		this.personasMaxCola = personasMaxCola;
	}
	
	public int getNumeroColas() {
		return colas.size();
	}
	
	public void crearColas() {
		for (int i = 0;i<numeroColas;i++) {
			colas.add(new Cola(personasMaxCola));
		}
	}
	
	
	public int calcularGenteRestante() {
		int total = 0;
		for (Cola c : colas ){
			total += c.getTamañoColaActual();
		}
		return total;
	}
	
	public synchronized void anyadirClienteACola(Cliente c,int numCola) {
		
		boolean metido = false;
		
		while (!metido) {
			if (!colas.get(numCola).getColaLlena()) {
				colas.get(numCola).anyadirACola(c);
				notifyAll(); 
		        return;
			} else {
				for (Cola cola : colas) {
					if (!cola.getColaLlena()) {
						cola.anyadirACola(c);
						metido = true;
						notifyAll();
						return;
					}
					
				}
				
				try {
					wait();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
			}
		}
		
		
		

	}
	
	public synchronized Cliente recojerClienteDeCola(int numCola) {
		Cliente cliente = null;
		
		while (cliente == null) {
			cliente = colas.get(numCola).sacarPrimeroEnCola();
			if (cliente == null) {
				for (Cola c : colas) {
					cliente = c.sacarPrimeroEnCola();
					if (cliente != null) {
						notifyAll();
						return cliente;
					}
				}
				
			}else {
				notifyAll();
				return cliente;
			}
			
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return cliente;
		
	}
}
