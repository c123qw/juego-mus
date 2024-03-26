package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;
import mus.gameobjects.PuntuadorMano;

public class Pares extends RondaCondicionada {
	public Pares(Game game){
		super(game, "PARES");
	}

	protected boolean tieneRonda(Jugador jugador) {
		return game.tienePares(jugador);
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) throws Exception {
		if(m2 == null)
			return true;
		return (new PuntuadorMano(m1)).puntuarPares() > (new PuntuadorMano(m2)).puntuarPares(); 
	}
	
	protected void sumarPunto() {}
	
	protected void jugarPunto() {}
	
	protected  int puntosMano(Jugador jugador) {
		return (new PuntuadorMano(jugador.getMano())).puntosPares();
	}

	@Override
	protected boolean tieneParaSumar(Jugador jugador) {
		return jugador.tienePares();
	}
}
