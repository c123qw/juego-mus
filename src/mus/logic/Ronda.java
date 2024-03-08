package mus.logic;

public abstract class Ronda {
	private int apuestaActual;
	private int turno;
	
	public Ronda(int pos_mano){
		apuestaActual = 0;
		turno = pos_mano;
	}
	
	public int getApuestaActual() {
		return apuestaActual;
	}
	
	public int getTurno() {
		return turno;
	}
	
	public abstract void jugar();
}
