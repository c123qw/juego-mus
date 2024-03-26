package mus.logic;
import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;
import mus.gameobjects.PuntuadorMano;

public class Grande extends RondaNoCondicionada {
	public Grande(Game game){
		super(game, "GRANDE");
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		if(m2 == null)
			return true;
		return (new PuntuadorMano(m1)).puntuarGrande() > (new PuntuadorMano(m2)).puntuarGrande(); 
	}

	@Override
	protected boolean tieneParaSumar(Jugador jugador) {
		return false;
	}
}
