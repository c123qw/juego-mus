package mus.logic;

import java.util.Arrays;
import java.util.List;

import mus.command.Command;
import mus.command.EnvidarCommand;
import mus.command.OrdagoCommand;
import mus.command.PasarCommand;
import mus.command.SubirCommand;
import mus.command.VerCommand;
import mus.exceptions.CommandExecuteException;
import mus.exceptions.OrdagoException;
import mus.gameobjects.Equipo;
import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;
import mus.view.Messages;

public abstract class RondaDeJuego extends Ronda{
	public static final List<Command> commandsEnviteInicial = Arrays.asList(new PasarCommand(), new EnvidarCommand(), new OrdagoCommand());
	public static final List<Command> commandsRespuestaEnvite = Arrays.asList(new PasarCommand(), new VerCommand(), new SubirCommand(), new OrdagoCommand());

	private Jugador jugadorApuesta;
	private int apuestaAnterior;
	private int apuestaActual;
	protected boolean hayEnvite;
	private boolean igualadas;
	private boolean robada;
	protected boolean seJuega;
	private boolean hayOrdago;
	protected boolean seJuegaPunto;
	protected boolean seSuman;
	
	public RondaDeJuego(Game game, String nombre){
		super(game, nombre);
		jugadorApuesta = null;
		apuestaAnterior = 0;
		apuestaActual = 0;
		hayEnvite = false;
		igualadas = false;
		robada = false;
		seJuega = true;
		hayOrdago = false;
	}
	
	public void jugar() throws Exception, CommandExecuteException, OrdagoException {
		System.out.println(String.format(Messages.EMPIEZA_RONDA, nombre));
		if(seJuega()) {
			if (enviteInicial()) {
				respuestaEnvite();
				if(robada)
					addPuntosRobados();
			}
		}
		if(seJuegaPunto)
			jugarPunto();
	}
	
	public void sumarPuntos()throws Exception {
		Mano mejor_mano = null;
		Equipo mejor_equipo = null;
		if(seJuega) {			
			for (int i = 0; i < Game.NUM_JUGADORES; i++) {
				Jugador jugador = getJugadorAt(i);
				if(greaterThan(jugador.getMano(), mejor_mano)) {
					mejor_mano = jugador.getMano();
					mejor_equipo = jugador.getEquipo();
				}
			}
			addPuntosEnvite(mejor_equipo);
			addPuntosEnPaso(mejor_equipo);//sobreescribir para pares y juego
		}
		else if (seSuman) {
			boolean encontrado = false;
			int i = 0;
			while ((i < Game.NUM_JUGADORES) && (!encontrado)) {
				Jugador jugador = getJugadorAt(i);
				if(tieneParaSumar(jugador)) {
					mejor_equipo = jugador.getEquipo();
					encontrado= true;
				}
				i++;
			}
			addPuntosEnPaso(mejor_equipo);
		}
		
		else{
			sumarPunto();
		}
	}
	
	private boolean enviteInicial() throws Exception, CommandExecuteException, OrdagoException {
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			if(tieneRonda(jugador)) {
				Command c = game.prompt(String.format(Messages.ENVITE_INICIAL,  jugador.getNombre()), RondaDeJuego.commandsEnviteInicial);
				if(c.execute(game, this, jugador))
					return true;
			}
		}
		return false;
	}
	
	private void respuestaEnvite() throws Exception, CommandExecuteException, OrdagoException {
		while(!igualadas && !robada) {
			robada = true;
			for (int i = 0; i < Game.NUM_JUGADORES; i++) {
				Jugador jugador = getJugadorAt(i);
				if(tieneRonda(jugador) && !game.sonPareja(jugador, jugadorApuesta)) {
					Command c = game.prompt(String.format(Messages.RESPUESTA_ENVITE,  jugador.getNombre()), RondaDeJuego.commandsRespuestaEnvite);
					if(c.execute(game, this, jugador))
						break;
				}
			}
		}
	}
	
	public boolean envidar(Jugador jugador, int envite) {
		hayEnvite = true;
		apuestaAnterior = 1;
		jugadorApuesta = jugador;
		apuestaActual += envite;
		return true;
	}
	
	public boolean ver() {
		igualadas = true;
		robada = false;
		apuestaAnterior = apuestaActual;
		return true;
	}
	
	public boolean subir(Jugador jugador, int subida) {
		igualadas = false;
		robada = false;
		jugadorApuesta = jugador;
		apuestaAnterior = apuestaActual;
		apuestaActual += subida;
		return true;
	}
	
	public boolean ordago(Jugador jugador) throws OrdagoException{
		if(hayOrdago)		throw new OrdagoException(String.format(Messages.TIRA_ORDAGO, jugador.getNombre(), nombre));
		else {
			hayOrdago = true;
			if(!hayEnvite)	envidar(jugador, 40);
			else			subir(jugador, 40);
		}
		return true;
	}
	
	private void addPuntosRobados() {
		game.addPuntos(jugadorApuesta.getEquipo(), apuestaAnterior);
	}
	
	protected void addPuntosEnvite(Equipo equipo) {
		if(!robada && hayEnvite)	game.addPuntos(equipo, apuestaActual);
	}
	
	protected abstract void addPuntosEnPaso(Equipo equipo);
	
	
	protected abstract boolean seJuega();
	
	protected abstract boolean tieneRonda(Jugador jugador);
	
	protected abstract void sumarPunto()throws Exception;
	
	protected abstract void jugarPunto() throws Exception, CommandExecuteException, OrdagoException;
	
	protected abstract boolean greaterThan(Mano m1, Mano m2) throws Exception;
	
	protected abstract boolean tieneParaSumar(Jugador jugador);
}
