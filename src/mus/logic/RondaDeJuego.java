package mus.logic;

import java.util.Arrays;
import java.util.List;

import mus.command.Command;
import mus.command.EnvidarCommand;
import mus.command.OrdagoCommand;
import mus.command.PasarCommand;
import mus.command.SubirCommand;
import mus.command.VerCommand;
import mus.exceptions.OrdagoException;
import mus.gameobjects.Equipo;
import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public abstract class RondaDeJuego extends Ronda{
	public static final List<Command> commandsEnviteInicial = Arrays.asList(new PasarCommand(), new EnvidarCommand(), new OrdagoCommand());
	public static final List<Command> commandsRespuestaEnvite = Arrays.asList(new PasarCommand(), new VerCommand(), new SubirCommand(), new OrdagoCommand());

	private Jugador jugadorApuesta;
	private int apuestaAnterior;
	private int apuestaActual;
	private boolean hayEnvite;
	private boolean igualadas;
	private boolean robada;
	protected boolean seJuega;
	private boolean hayOrdago;
	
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
	
	public void jugar() throws OrdagoException {
		System.out.println("\n###############    COMIENZA LA RONDA DE " + nombre + "    ###############");
		if(seJuega()) {
				if (enviteInicial()) {
					respuestaEnvite();
					if(robada)
						addPuntosRobados();
				}
		}
		jugarPunto();
	}
	
	public void sumarPuntos() {
		if(seJuega) {
			if(!robada) {
				Mano mejor_mano = null;
				Equipo mejor_equipo = null;
				for (int i = 0; i < Game.NUM_JUGADORES; i++) {
					Jugador jugador = getJugadorAt(i);
					if(greaterThan(jugador.getMano(), mejor_mano)) {
						mejor_mano = jugador.getMano();
						mejor_equipo = jugador.getEquipo();
					}
				}
				if(hayEnvite) 	addPuntosEnvite(mejor_equipo);
				else			addPuntosEnPaso(mejor_equipo);//sobreescribir para pares y juego
			}
		}
		sumarPunto();
	}
	
	private boolean enviteInicial() throws OrdagoException {
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			if(tieneRonda(jugador)) {
				Command c = game.prompt(nombre + " que quieres hacer?([P]asar/[E]nvidar [ENVITE]/[O]rdago", RondaDeJuego.commandsEnviteInicial);
				if(c.execute(game, this, jugador))
					return true;
			}
		}
		return false;
	}
	
	private void respuestaEnvite() throws OrdagoException{
		while(!igualadas && !robada) {
			robada = true;
			for (int i = 0; i < Game.NUM_JUGADORES; i++) {
				Jugador jugador = getJugadorAt(i);
				if(tieneRonda(jugador) && !game.sonPareja(jugador, jugadorApuesta)) {
					Command c = game.prompt(nombre + " que quieres hacer?([P]asar/[V]er/[S]ubir/[O]rdago", RondaDeJuego.commandsRespuestaEnvite);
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
		if(hayOrdago)		throw new OrdagoException(String.format("%s se tira ordago en ", jugador.getNombre(), nombre));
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
		game.addPuntos(equipo, apuestaActual);
	}
	
	protected void addPuntosEnPaso(Equipo equipo) {
		game.addPuntos(equipo, 1);
	}
	
	
	protected abstract boolean seJuega();
	
	protected abstract boolean tieneRonda(Jugador jugador);
	
	protected abstract void sumarPunto();
	
	protected abstract void jugarPunto() throws OrdagoException;
	
	protected abstract boolean greaterThan(Mano m1, Mano m2);
}
