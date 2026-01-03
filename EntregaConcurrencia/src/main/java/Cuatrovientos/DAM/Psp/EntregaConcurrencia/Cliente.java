package Cuatrovientos.DAM.Psp.EntregaConcurrencia;

public class Cliente {
	private int id;
	private boolean tieneEntrada;
	
	public Cliente (int id) {
		this.id = id;
	}
	
	public void setTieneEntrada(Boolean condicion) {
		this.tieneEntrada = condicion;
	}
	
	public boolean getTieneEntrada() {
		return this.getTieneEntrada();
	}
	
	public int getId() {
		return this.id;
	}
}
