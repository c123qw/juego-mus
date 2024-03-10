package mus.logic;

import mus.gameobjects.Jugador;

public abstract class Ronda {
	protected Game game;
	protected int apuestaActual;
	protected Jugador jugadorApuesta;
	
	public Ronda(Game game){
		this.game = game;
		apuestaActual = 0;
		jugadorApuesta = null;
	}
	
	public int getApuestaActual() {
		return apuestaActual;
	}
	
	public int getMano() {
		return game.getMano();
	}
	
	public abstract void jugar();
}
