package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public class Pares extends RondaCondicionada {
	public Pares(Game game){
		super(game, "PARES");
	}
	
	public int puntuar(Mano mano) {
		return -1;//mano.puntuarPares();
	}

	public boolean tieneRonda(Jugador jugador) {
		return game.tienePares(jugador);
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		return m1.puntuarPares() > m2.puntuarPares(); 
	}
}
