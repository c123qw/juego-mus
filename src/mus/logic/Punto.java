package mus.logic;

import mus.gameobjects.Mano;

public class Punto extends Ronda {
	public Punto(Game game){
		super(game, "PUNTO");
	}
	
	public int puntuar(Mano mano) {
		return mano.puntuarPunto();
	}
}
