package mus.logic;

import mus.gameobjects.Mano;

public class Punto extends Ronda {
	public Punto(Game game){
		super(game, "PUNTO");
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		return m1.puntuarPunto() > m2.puntuarPunto();
	}
	
	
	

	public int puntuar(Mano mano) {
		return mano.puntuarPunto();
	}
	
}
