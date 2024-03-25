package mus.logic;
import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public class Grande extends RondaNoCondicionada {
	public Grande(Game game){
		super(game, "GRANDE");
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		if(m2 == null)
			return true;
		return m1.puntuarGrande() > m2.puntuarGrande(); 
	}

	@Override
	protected boolean tieneParaSumar(Jugador jugador) {
		return false;
	}
}
