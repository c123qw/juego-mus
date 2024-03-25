package mus.logic;

import mus.exceptions.OrdagoException;
import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public class Juego extends RondaCondicionada {
	private Punto punto;
	
	public Juego(Game game){
		super(game, "JUEGO");
		seJuega = false;
		punto = new Punto(game);
	}
	
	protected boolean tieneRonda(Jugador jugador) {
		if(game.tieneJuego(jugador)) {
			System.out.println(String.format("El jugador %s tiene juego", jugador));
			return true;
		}
		System.out.println(String.format("El jugador %s NO tiene juego", jugador));
		return false;
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		if(m2 == null)
			return true;
		return m1.puntuarJuego() > m2.puntuarJuego();
	}
	
	protected void sumarPunto() {
		punto.sumarPuntos();
	}
	
	protected void jugarPunto() throws OrdagoException{
		punto.jugar();
	}
	
	protected  int puntosMano(Jugador jugador) {
		if(jugador.tieneJuego())
			return jugador.getMano().puntosJuego();
		return 0;
	}

	@Override
	protected boolean tieneParaSumar(Jugador jugador) {
		return jugador.tieneJuego();
	}
}
