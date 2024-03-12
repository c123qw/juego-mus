package mus.logic;

import mus.gameobjects.Mano;

public class Chica extends Ronda {
	public Chica(Game game){
		super(game, "CHICA");
	}
	
	public int puntuar(Mano mano) {
		return mano.puntuarChica();
	}
}
