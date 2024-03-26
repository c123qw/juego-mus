package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;
import mus.gameobjects.PuntuadorMano;

public class Chica extends RondaNoCondicionada{
	public Chica(Game game){
		super(game, "CHICA");
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		if(m2 == null)
			return true;
		return (new PuntuadorMano(m1)).puntuarChica() > (new PuntuadorMano(m2)).puntuarChica(); 
	}

	@Override
	protected boolean tieneParaSumar(Jugador jugador) {
		return false;
	}
}
