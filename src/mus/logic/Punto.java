package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public class Punto extends RondaNoCondicionada{
	public Punto(Game game){
		super(game, "PUNTO");
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		if(m2 == null)
			return true;
		return m1.puntuarPunto() > m2.puntuarPunto();
	}

	@Override
	protected boolean tieneParaSumar(Jugador jugador) {
		return false;
	}
}
