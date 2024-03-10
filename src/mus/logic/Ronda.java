package mus.logic;

public abstract class Ronda {
	protected Game game;
	private int apuestaActual;
	
	public Ronda(Game game){
		this.game = game;
		apuestaActual = 0;
	}
	
	public int getApuestaActual() {
		return apuestaActual;
	}
	
	public int getMano() {
		return game.getMano();
	}
	
	public abstract void jugar();
}
