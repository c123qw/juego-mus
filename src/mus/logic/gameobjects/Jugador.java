package mus.logic.gameobjects;

import java.util.List;

import mus.control.commands.Command;
import mus.exceptions.CommandExecuteException;
import mus.exceptions.OrdagoException;
import mus.logic.Game;
import mus.logic.Mus;
import mus.logic.RondaDeJuego;
import mus.view.Messages;

public class Jugador {
	private Game game;
	private Mano mano;
	private Equipo equipo;
	private String nombre;
	
	public Jugador(Game game, Equipo equipo, String nombre) {
		this.game = game;
		this.mano = new Mano();
		this.equipo = equipo;
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}
	
	public Equipo getEquipo() {
		return equipo;
	}
	
	public boolean esDe(Equipo equipo) {
		return this.equipo.equals(equipo);
	}
	
	public boolean esParejaDe(Jugador jugador) {
		return equipo.getNombre() == jugador.getEquipo().getNombre();
	}
	
	public Mano getMano() {
		return mano;
	}
	
	public int getNumCartas() {
		return mano.getNumCartas();
	}
	
	public void recibirCarta(Carta carta) throws Exception {
		mano.add(carta);
	}
	
	public void tirarCarta(Carta carta) throws Exception, CommandExecuteException{
		mano.remove(carta);
	}
	
	public void tirarseTodas() throws CommandExecuteException{
		for(int i = 0; i < mano.getNumCartas(); i++) {
			Carta c = mano.getCarta(i);
			game.anyadirMonton(c);
		}
		mano = new Mano();
	}

	public boolean tienePares(){
		return mano.tienePares();
   	}
	
	public boolean tieneJuego(){
   		return mano.tieneJuego();
   	}

	public boolean quiereMus() throws Exception, CommandExecuteException, OrdagoException{
		Command c = game.prompt(String.format(Messages.MUS, nombre), Mus.availableCommands);
		return c.execute(game, null, this);
	}
	
	public void darseMus() throws Exception, CommandExecuteException, OrdagoException{
		Command c = game.prompt(String.format(Messages.TIRAR_CARTAS, nombre), Mus.tirarCartas);
		Mano aux = new Mano(mano);
		try {
			c.execute(game, null, this);
		} catch(CommandExecuteException cee) {
			mano = aux;
			System.out.println(cee.getMessage());
			darseMus();
		}
		
	}
	
	public boolean enviteInicial(RondaDeJuego ronda) throws Exception, CommandExecuteException, OrdagoException {
		Command c = game.prompt(String.format(Messages.ENVITE_INICIAL, nombre), RondaDeJuego.commandsEnviteInicial);
		return c.execute(game, ronda, this);
	}
	
	public boolean respuestaEnvite(RondaDeJuego ronda) throws Exception, CommandExecuteException, OrdagoException {
		Command c = game.prompt(String.format(Messages.RESPUESTA_ENVITE,  nombre), RondaDeJuego.commandsRespuestaEnvite);
		return c.execute(game, ronda, this);
	}
	
	public boolean pedirComando(RondaDeJuego ronda, String msg, List<Command> comandosPosibles) throws Exception, CommandExecuteException, OrdagoException {
		Command c = game.prompt(String.format(msg,  nombre), comandosPosibles);
		return c.execute(game, ronda, this);
	}
	
	public String toString() {
		StringBuilder j = new StringBuilder();
		j.append(nombre).append("->").append(mano);
		return j.toString();
	}
}
