package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;
import mus.gameobjects.PuntuadorMano;

public class Punto extends RondaNoCondicionada{
	public Punto(Game game){
		super(game, "PUNTO");
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		if(m2 == null)
			return true;
		return new PuntuadorMano(m1).puntuarPunto() > new PuntuadorMano(m2).puntuarPunto();
	}

	@Override
	protected boolean tieneParaSumar(Jugador jugador) {
		return false;
	}
}
