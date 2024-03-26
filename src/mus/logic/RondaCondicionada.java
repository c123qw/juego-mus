package mus.logic;

import mus.gameobjects.Equipo;
import mus.gameobjects.Jugador;
import mus.view.Messages;

public abstract class RondaCondicionada extends RondaDeJuego {
	public RondaCondicionada(Game game, String nombre){
		super(game, nombre);
	}
	
	protected boolean seJuega(){
		boolean equipo1 = false;
		boolean equipo2 = false;
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			boolean tieneRonda = tieneRonda(jugador);
			System.out.println(String.format(Messages.TIENE_RONDA, jugador.getNombre(), (tieneRonda ? " " : "no "), nombre));
			if(i % 2 == 0) equipo1 = tieneRonda | equipo1;
			else equipo2 = tieneRonda | equipo2;
		}
		seJuegaPunto = (equipo1 == false) && (equipo2 == false);
		seJuega = equipo1 && equipo2;
		seSuman = !seJuega && (equipo1 || equipo2);
		return seJuega;
	}
	
	protected void addPuntosEnPaso(Equipo equipo) {
		int puntos = 0;
		for(int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			if(jugador.esDe(equipo))
				puntos += puntosMano(jugador);
		}
		game.addPuntos(equipo, puntos);
	}
	
	protected abstract int puntosMano(Jugador jugador);
}
