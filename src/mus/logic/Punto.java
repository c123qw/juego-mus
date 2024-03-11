package mus.logic;

import mus.gameobjects.Mano;

public class Punto extends Ronda {
	Punto(Game game){
		super(game, "PUNTO");
	}
	
	protected int puntuar(Mano mano) {
		return mano.puntuarPunto();
	}
}
