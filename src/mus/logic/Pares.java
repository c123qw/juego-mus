package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public class Pares extends RondaCondicionada {
	public Pares(Game game){
		super(game, "PARES");
	}

	protected boolean tieneRonda(Jugador jugador) {
		if(game.tienePares(jugador)) {
			System.out.println(String.format("El jugador %s tiene pares", jugador));
			return true;
		}
		System.out.println(String.format("El jugador %s NO tiene pares", jugador));
		return false;
		
		//return game.tienePares(jugador);
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		if(m2 == null)
			return true;
		return m1.puntuarPares() > m2.puntuarPares(); 
	}
	
	protected void sumarPunto() {}
	
	protected void jugarPunto() {}
	
	protected  int puntosMano(Jugador jugador) {
		return jugador.getMano().puntosPares();
	}

	@Override
	protected boolean tieneParaSumar(Jugador jugador) {
		return jugador.tienePares();
	}
}
