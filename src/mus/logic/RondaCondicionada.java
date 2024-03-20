package mus.logic;

import mus.gameobjects.Jugador;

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
			
			System.out.println(jugador.getNombre() + (tieneRonda ? " " : "no ") + "tiene " + nombre);
			
			if(i % 2 == 0) equipo1 = tieneRonda | equipo1;
			else equipo2 = tieneRonda | equipo2;
		}
		seJuegaPunto = (equipo1 == false) && (equipo2 == false);
		seJuega = equipo1 && equipo2;
		return seJuega;
	}
}
