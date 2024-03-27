package mus.logic;

import mus.exceptions.CommandExecuteException;
import mus.exceptions.OrdagoException;
import mus.logic.gameobjects.Jugador;

public abstract class Ronda {
	protected GameRondas game;
	protected String nombre;
	
	public Ronda(GameRondas game, String nombre){
		this.game = game;
		this.nombre = nombre;
	}
	
	protected int getMano() {
		return game.getMano();
	}
	
	protected Jugador getJugadorAt(int pos) {
		return game.getJugadorAt(pos);
	}
	
	public abstract void jugar() throws Exception, CommandExecuteException, OrdagoException;
	
	public abstract void sumarPuntos()throws Exception;
}
