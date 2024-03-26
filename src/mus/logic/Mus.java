package mus.logic;

import java.util.Arrays;
import java.util.List;

import mus.command.Command;
import mus.command.CortarCommand;
import mus.command.MusCommand;
import mus.command.TirarCartasCommand;
import mus.exceptions.CommandExecuteException;
import mus.exceptions.OrdagoException;
import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;
import mus.view.Messages;

public class Mus extends Ronda {
	public static final List<Command> availableCommands = Arrays.asList(new MusCommand(), new CortarCommand());
	public static final List<Command> tirarCartas = Arrays.asList(new TirarCartasCommand());
	
	public Mus(Game game){
		super(game, "MUS");
	}
	
	public void jugar() throws CommandExecuteException, OrdagoException {
		System.out.println(String.format(Messages.START_ROUND, nombre));
		while(todosMus()) {
			System.out.println(Messages.HAY_MUS);
			tirarCartas();
			repartirTrasMus();
			System.out.println(game);
		}
	}
	
	public void sumarPuntos() {}
	
	private boolean todosMus() throws CommandExecuteException, OrdagoException{
		for(int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			if(!quiereMus(jugador))
				return false;
		}
		return true;
	}
	
	private void tirarCartas() throws CommandExecuteException, OrdagoException{
		int pos_mano = getMano();
		for (int i = pos_mano; i >= 0; i--)
			game.darseMus(game.getJugadores().get(i));
		for (int j = game.getJugadores().size() - 1; j > pos_mano; j--)
			game.darseMus(game.getJugadores().get(j));
	}
	
	private void repartirTrasMus() {
		for(int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jug = getJugadorAt(i);
			int cartas_a_repartir = Mano.MAX_CARTAS_MANO - getNumCartas(jug);
    		for (int j = 0; j < cartas_a_repartir; j++)
    			repartirCarta(jug);
		}
	}
	
	private boolean quiereMus(Jugador jugador) throws CommandExecuteException, OrdagoException{
		return game.quiereMus(jugador);
	}
	
	private int getNumCartas(Jugador jugador) {
		return game.getNumCartas(jugador);
	}
	
	private void repartirCarta(Jugador jugador) {
		game.repartirCarta(jugador);
	}

}


