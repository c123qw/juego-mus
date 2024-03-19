package mus.logic;

import mus.gameobjects.Mano;

public class Chica extends RondaNoCondicionada{
	public Chica(Game game){
		super(game, "CHICA");
	}
	
	public boolean greaterThan(Mano m1, Mano m2) {
		return m1.puntuarChica() > m2.puntuarChica(); 
	}
}
