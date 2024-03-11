package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public class Juego extends RondaCondicionada {
	private boolean seJuega;
	private Punto punto;
	Juego(Game game){
		super(game, "JUEGO");
		seJuega = false;
		punto = null;
	}
	
	public boolean jugar() {
		if (!super.jugar()) {
			seJuega = true;
			punto = new Punto(game);
			punto.jugar();
		}
		return true;
	}
	
	protected int puntuar(Mano mano) {
		if(seJuega)
			return mano.puntuarJuego();
		else
			return punto.puntuar(mano);
	}
	
	protected boolean tieneRonda(Jugador jugador) {
		return game.tieneJuego(jugador);
	}
}
