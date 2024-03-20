package mus.logic;

import mus.exceptions.OrdagoException;
import mus.gameobjects.Jugador;

public abstract class Ronda {
	protected Game game;
	protected String nombre;
	
	public Ronda(Game game, String nombre){
		this.game = game;
		this.nombre = nombre;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	protected int getMano() {
		return game.getMano();
	}
	
	protected Jugador getJugadorAt(int pos) {
		return game.getJugadorAt(pos);
	}
	
	public abstract void jugar() throws OrdagoException;
	
	public abstract void sumarPuntos();
}
