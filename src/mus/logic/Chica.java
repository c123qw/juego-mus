package mus.logic;

import mus.gameobjects.Mano;

public class Chica extends Ronda {
	public Chica(Game game){
		super(game, "CHICA");
	}
	
	public int puntuar(Mano mano) {
		return mano.puntuarChica();
	}
	//Verifica si la mano m1 es mayor que la mano m2
	protected boolean greaterThan(Mano m1, Mano m2) {
		return m1.puntuarChica() > m2.puntuarChica(); 
	}
}
