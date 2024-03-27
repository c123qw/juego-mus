package mus.logic;

import mus.exceptions.CommandExecuteException;
import mus.exceptions.OrdagoException;
import mus.exceptions.OtraException;
import mus.logic.gameobjects.Jugador;
import mus.logic.gameobjects.Mano;
import mus.logic.gameobjects.PuntuadorMano;

public class Juego extends RondaCondicionada {
	private Punto punto;
	
	public Juego(GameRondas game){
		super(game, "JUEGO");
		punto = new Punto(game);
	}
	
	protected boolean tieneRonda(Jugador jugador) {
		return game.tieneJuego(jugador);
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		if(m2 == null)
			return true;
		return (new PuntuadorMano(m1)).puntuarJuego() > (new PuntuadorMano(m2)).puntuarJuego();
	}
	
	protected void sumarPunto() throws OtraException{
		punto.sumarPuntos();
	}
	
	protected void jugarPunto() throws OtraException, CommandExecuteException, OrdagoException{
		punto.jugar();
	}
	
	protected  int puntosMano(Jugador jugador) {
		return (new PuntuadorMano(jugador.getMano())).puntosJuego();
	}
}
