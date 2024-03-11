package mus.logic;

import mus.gameobjects.Jugador;

public class Mus extends Ronda {
	Mus(Game game){
		super(game, "MUS");
	}
	
	public boolean jugar() {
		System.out.println("###############    COMIENZA LA RONDA DE " + nombre + "    ###############");
		while(quierenMus())
			darseMus();
		return true;
	}
	
	private boolean quierenMus() {
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			if(!game.quiereMus(jugador))
				return false;
		}
		return true;
	}
	
	private void darseMus() {
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			game.darseMus(jugador);
		}
	}
	
	public void sumarPuntos() {}
}


