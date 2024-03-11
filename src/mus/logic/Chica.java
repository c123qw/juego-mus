package mus.logic;

import mus.gameobjects.Mano;

public class Chica extends Ronda {
	Chica(Game game){
		super(game, "CHICA");
	}
	
	protected int puntuar(Mano mano) {
		return mano.puntuarChica();
	}
}
