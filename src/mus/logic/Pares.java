package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public class Pares extends RondaCondicionada {
	public Pares(Game game){
		super(game, "PARES");
	}
	
	public int puntuar(Mano mano) {
		return mano.puntuarPares();
	}

	public boolean tieneRonda(Jugador jugador) {
		return game.tienePares(jugador);
	}
}
