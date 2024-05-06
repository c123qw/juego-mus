package mus.logic;

import java.util.Arrays;
import java.util.List;

import mus.control.commands.Command;
import mus.control.commands.EnvidarCommand;
import mus.control.commands.OrdagoCommand;
import mus.control.commands.PasarCommand;
import mus.control.commands.SubirCommand;
import mus.control.commands.VerCommand;
import mus.exceptions.OrdagoException;
import mus.logic.gameobjects.Equipo;
import mus.logic.gameobjects.Jugador;
import mus.logic.gameobjects.Mano;
import mus.view.Messages;

public abstract class RondaDeJuego extends Ronda{
	public static final List<Command> commandsEnviteInicial = Arrays.asList(new PasarCommand(), new EnvidarCommand(), new OrdagoCommand());
	public static final List<Command> commandsRespuestaEnvite = Arrays.asList(new PasarCommand(), new VerCommand(), new SubirCommand(), new OrdagoCommand());
	public static final List<Command> commandsRespuestaEnviteOrdago = Arrays.asList(new PasarCommand(), new VerCommand(), new OrdagoCommand());

	protected Jugador jugadorApuesta;
	protected int apuestaAnterior;
	protected int apuestaActual;
	protected boolean hayEnvite;
	private boolean igualadas;
	protected boolean robada;
	private boolean hayOrdago;
	
	public RondaDeJuego(GameRondas game, String nombre){
		super(game, nombre);
		jugadorApuesta = null;
		apuestaAnterior = 0;
		apuestaActual = 0;
		hayEnvite = false;
		igualadas = false;
		robada = false;
		hayOrdago = false;
	}
	
	public void jugarRonda() throws OrdagoException {
		if (enviteInicial()) {
			respuestaEnvite();
			if(robada)
				addPuntosRobados();
		}
	}
	
	private boolean enviteInicial() throws OrdagoException {
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			if(tieneRonda(jugador)) {
				if(enviteInicial(jugador))
					return true;
			}
		}
		return false;
	}
	
	private void respuestaEnvite() throws OrdagoException {
		while(!igualadas && !robada) {
			robada = true;
			for (int i = 0; i < Game.NUM_JUGADORES; i++) {
				Jugador jugador = getJugadorAt(i);
				if(tieneRonda(jugador) && !game.sonPareja(jugador, jugadorApuesta)) {
					if(respuestaEnvite(jugador))
						break;
				}
			}
		}
	}
	
	public boolean enviteInicial(Jugador jugador) throws OrdagoException{
		return game.enviteInicial(this, jugador, Messages.ENVITE_INICIAL, RondaDeJuego.commandsEnviteInicial);
	}
	
	public boolean respuestaEnvite(Jugador jugador) throws OrdagoException {
		if(!hayOrdago)	return game.respuestaEnvite(this, jugador, Messages.RESPUESTA_ENVITE, RondaDeJuego.commandsRespuestaEnvite);
		else			return game.respuestaEnvite(this, jugador, Messages.RESPUESTA_ENVITE_ORDAGO, RondaDeJuego.commandsRespuestaEnviteOrdago);
	}
	
	public boolean envidar(Jugador jugador, int envite) {
		hayEnvite = true;
		robada = true;
		apuestaAnterior = 1;
		jugadorApuesta = jugador;
		apuestaActual = envite;
		return true;
	}
	
	public boolean ver(Jugador jugador) throws OrdagoException{
		igualadas = true;
		robada = false;
		apuestaAnterior = apuestaActual;
		if(hayOrdago)	throw new OrdagoException(String.format(Messages.TIRA_ORDAGO, jugador.getNombre(), nombre));
		return true;
	}
	
	public boolean subir(Jugador jugador, int subida) {
		igualadas = false;
		robada = false;
		hayEnvite = true;
		jugadorApuesta = jugador;
		apuestaAnterior = apuestaActual;
		apuestaActual += subida;
		return true;
	}
	
	public boolean ordago(Jugador jugador) throws OrdagoException{
		if(hayOrdago)	ver(jugador);
		hayOrdago = true;
		if(!hayEnvite)	envidar(jugador, 40);
		else			subir(jugador, 40);
		return true;
	}
	
	public void addPuntosJugados(){
		Mano mejor_mano = null;
		Equipo mejor_equipo = null;
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			//Jugador jugador = getJugadorAt(i);
			Jugador jugador = game.getJugador(i);
			if(greaterThan(jugador.getMano(), mejor_mano)) {
				mejor_mano = jugador.getMano();
				mejor_equipo = jugador.getEquipo();
			}
		}
		addPuntosEnvite(mejor_equipo);
		addPuntosEnPaso(mejor_equipo);
	}

	public void addPuntosRobados() {
		game.addPuntos(jugadorApuesta.getEquipo(), apuestaAnterior);
	}
	
	protected void addPuntosEnvite(Equipo equipo) {
		if(!robada && hayEnvite)	game.addPuntos(equipo, apuestaActual);
	}
	
	public boolean getRobada() {
		return robada;
	}
	
	
	protected abstract void addPuntosEnPaso(Equipo equipo);
	
	protected abstract boolean tieneRonda(Jugador jugador);
	
	protected abstract boolean greaterThan(Mano m1, Mano m2);
}
