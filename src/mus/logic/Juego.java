package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public class Juego extends RondaCondicionada {
	private Punto punto;
	
	public Juego(Game game){
		super(game, "JUEGO");
		seJuega = false;
		punto = new Punto(game);
	}
	
	public boolean tieneRonda(Jugador jugador) {
		return game.tieneJuego(jugador);
	}
	
	public boolean greaterThan(Mano m1, Mano m2) {
		return m1.puntuarJuego() > m2.puntuarJuego();
	}
	
	protected void sumarPunto() {
		punto.sumarPuntos();
	}
	
	protected void jugarPunto() {
		punto.jugar();
	}
}
