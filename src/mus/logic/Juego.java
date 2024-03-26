package mus.logic;

import mus.exceptions.CommandExecuteException;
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
		return game.tieneJuego(jugador);
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		if(m2 == null)
			return true;
		return m1.puntuarJuego() > m2.puntuarJuego();
	}
	
	protected void sumarPunto() throws Exception{
		punto.sumarPuntos();
	}
	
	protected void jugarPunto() throws Exception, CommandExecuteException, OrdagoException{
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
