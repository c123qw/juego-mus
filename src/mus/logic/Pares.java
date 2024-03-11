package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public class Pares extends RondaCondicionada {
	Pares(Game game){
		super(game, "PARES");
	}
	
	protected int puntuar(Mano mano) {
		return mano.puntuarPares();
	}

	protected boolean tieneRonda(Jugador jugador) {
		return game.tienePares(jugador);
	}
}
