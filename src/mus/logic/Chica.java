package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public class Chica extends RondaNoCondicionada{
	public Chica(Game game){
		super(game, "CHICA");
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		if(m2 == null)
			return true;
		return m1.puntuarChica() > m2.puntuarChica(); 
	}

	@Override
	protected boolean tieneParaSumar(Jugador jugador) {
		return false;
	}
}
