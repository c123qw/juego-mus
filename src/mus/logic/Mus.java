package mus.logic;

import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public class Mus extends Ronda {
	public Mus(Game game){
		super(game, "MUS");
	}
	
	public boolean jugar() {
		System.out.println("###############    COMIENZA LA RONDA DE " + nombre + "    ###############");
		while(todosMus()) {
			//hay que tener en cuenta que si se acaban las cartas hay que barajar las tiradas y repartir esas asi que hay que guardar las cartas tiradas.
			tirarCartas();
			repartirTrasMus();
		}
		return true;
	}
	
	private boolean todosMus() {
		int pos_mano = game.getMano();
		for (int i = pos_mano; i < game.getJugadores().size() + pos_mano; i++) {
			int indice = i % game.getJugadores().size();
			if(!game.quiereMus(game.getJugadores().get(indice)))
				return false;
		}
		return true;
	}
	
	private void tirarCartas() {
		int pos_mano = game.getMano();
		for (int i = pos_mano; i >= 0; i--)
			game.darseMus(game.getJugadores().get(i));
		for (int j = game.getJugadores().size() - 1; j > pos_mano; j--)
			game.darseMus(game.getJugadores().get(j));
	}
	
	private void repartirTrasMus() {
		int pos_mano = game.getMano();
		for (int i = pos_mano; i < game.getJugadores().size() + pos_mano; i++) {
			int indice = i % game.getJugadores().size();
			Jugador jug = game.getJugadores().get(indice);
			int cartas_a_repartir = Mano.MAX_CARTAS_MANO - jug.getNumCartas();
    		for (int j = 0; j < cartas_a_repartir; j++) {
    			jug.recibirCarta(game.getBaraja().repartirCarta());
    		}
		}
		for (int j = 0; j < Game.NUM_JUGADORES; j++) {
			Jugador jugador = getJugadorAt(j);
			jugador.getMano().ordenarMano();
		}
	}
	
	public void sumarPuntos() {}
}


