package mus.logic;

import java.util.Arrays;
import java.util.List;

import mus.control.commands.Command;
import mus.control.commands.CortarCommand;
import mus.control.commands.MusCommand;
import mus.control.commands.TirarCartasCommand;
import mus.exceptions.OrdagoException;
import mus.exceptions.RepartirCartaException;
import mus.logic.gameobjects.Jugador;
import mus.logic.gameobjects.Mano;
import mus.view.Messages;

public class Mus extends Ronda {
	public static final List<Command> availableCommands = Arrays.asList(new MusCommand(), new CortarCommand());
	public static final List<Command> tirarCartas = Arrays.asList(new TirarCartasCommand());
	
	public Mus(GameRondas game){
		super(game, "MUS");
	}
	
	public void jugar() {
		System.out.println(String.format(Messages.EMPIEZA_RONDA, nombre));
		while(todosMus()) {
			System.out.println(Messages.HAY_MUS);
			tirarCartas();
			repartirTrasMus();
			System.out.println(game);
		}
	}
	
	public void sumarPuntos() {}
	
	private boolean todosMus(){
		for(int i = 0; i < Game.NUM_JUGADORES; i++)
			if(!quiereMus(getJugadorAt(i)))		return false;
		
		return true;
	}
	
	private void tirarCartas(){
		for(int i = Game.NUM_JUGADORES - 1; i >= 0; i--)
			darseMus(getJugadorAt(i));
	}
	
	private void repartirTrasMus(){
		try {
			for(int i = 0; i < Game.NUM_JUGADORES; i++) {
				Jugador jug = getJugadorAt(i);
				int cartas_a_repartir = Mano.MAX_CARTAS_MANO - getNumCartas(jug);
	    		for (int j = 0; j < cartas_a_repartir; j++)
	    			repartirCarta(jug);
			}
		}catch(RepartirCartaException rce) {System.out.println(rce);}		//Esto no debería pasar nunca
	}
	
	private boolean quiereMus(Jugador jugador){
		try{
			return game.pedirComando(null, jugador, Messages.MUS, Mus.availableCommands);
		}catch(OrdagoException oe) {
			System.out.println("HA HABIDO ORDAGO EN MUS. RARETE LAS NALGAS DE SOFIA VERGARA" + oe);		//Esto no debería pasar nunca
			return true;
		}
	}
	
	private void darseMus(Jugador jugador){
		try {
			game.pedirComando(null, jugador, Messages.TIRAR_CARTAS, Mus.tirarCartas);
		}catch(OrdagoException oe) {
			System.out.println("HA HABIDO ORDAGO AL TIRAR CARTAS EN MUS. RARETE LAS NALGAS DE SOFIA VERGARA" + oe);		//Esto no debería pasar nunca
		}
	}
	
	private int getNumCartas(Jugador jugador) {
		return game.getNumCartas(jugador);
	}
	
	private void repartirCarta(Jugador jugador) throws RepartirCartaException {
		game.repartirCarta(jugador);
	}
}