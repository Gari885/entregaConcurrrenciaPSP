package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

import java.util.ArrayList;
import java.util.List;

public class GestorColas {
	private int numeroColas;
	private List<Cola> colas = new ArrayList<Cola>();
	
	public GestorColas(int numeroColas) {
		this.numeroColas = numeroColas;
	}
	
	public void crearColas() {
		for (int i = 0;i<numeroColas;i++) {
			colas.add(new Cola());
		}
	}
	
	public synchronized void anyadirClienteACola(Cliente c,int numCola) {
		
		boolean metido = false;
		
		while (!metido) {
			if (!colas.get(numCola - 1).getColaLlena()) {
				colas.get(numCola - 1).anyadirACola(c);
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
			cliente = colas.get(numCola - 1).sacarPrimeroEnCola();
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
