package mus.logic;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;

import mus.command.Command;
import mus.command.CortarCommand;
import mus.command.EnvidarCommand;
import mus.command.MusCommand;
import mus.command.OrdagoCommand;
import mus.command.PasarCommand;
import mus.gameobjects.Equipo;
import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public abstract class RondaDeJuego extends Ronda{
	public static final List<Command> commandsEnviteInicial = Arrays.asList(new PasarCommand(), new EnvidarCommand(), new OrdagoCommand());
	
	private Jugador jugadorApuesta;
	private int apuestaAnterior;
	private int apuestaActual;
	protected boolean hayEnvite;
	private boolean igualadas;
	protected boolean robada;
	protected boolean seJuega;
	
	public RondaDeJuego(Game game, String nombre){
		super(game, nombre);
		jugadorApuesta = null;
		apuestaAnterior = 0;
		apuestaActual = 0;
		hayEnvite = false;
		igualadas = false;
		robada = false;
		seJuega = true;
	}
	
	public void jugar() {
		System.out.println("\n###############    COMIENZA LA RONDA DE " + nombre + "    ###############");
		if(seJuega()) {
			try {
				if (enviteInicial()) {
					if(!respuestaEnvite()) 
						addPuntosRobados();
				}
			} catch(Exception e) {
				apuestaActual = 40;
				sumarPuntos();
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
				else			addPuntosEnPaso(mejor_equipo);
			}
		}
		sumarPunto();
	}
	
	private boolean enviteInicial() throws Exception {
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			if(tieneRonda(jugador)) {
				Command c = game.prompt(nombre + " que quieres hacer?([P]asar/[E]nvidar [ENVITE]/[O]rdago", RondaDeJuego.commandsEnviteInicial);
				return c.execute(game, jugador);
			}
		}
		return false;
	}
	
	private boolean respuestaEnvite() throws Exception{
		while(!igualadas || !robada) {
			robada = true;
			for (int i = 0; i < Game.NUM_JUGADORES; i++) {
				Jugador jugador = getJugadorAt(i);
				if(tieneRonda(jugador) && !game.sonPareja(jugador, jugadorApuesta)) {
					String accion = elegirAccion(jugador, "Ves(V), subes(S) o pasas(P)?");
					if (accion.equals("V")) {
						ver();
						return true;
					}
					else if (accion.equals("S")) {
						subir(jugador);
						return true;
					}
				}
			}	
		}
		return false;
	}
	
	private String elegirAccion(Jugador jugador, String msg) {
		try {
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			System.out.println(jugador.getNombre() + msg);
			return reader.readLine();
			
		} catch(IOException e) {
			System.out.println("Error al leer la entrada. Se vuelve a intentar");
			return elegirAccion(jugador, msg);
		}
	}
	
	private void envidar(Jugador jugador) throws Exception {
		hayEnvite = true;
		apuestaAnterior = 1;
		jugadorApuesta = jugador;
		int envite = envite(jugador, "cuantas quieres envidar?[2-40]-Ordago(-1)");
		if(envite == -1)
			throw new Exception("ORDAGO DE " + jugador.getNombre());
		apuestaActual += envite;
	}
	
	private void ver() {
		igualadas = true;
		robada = false;
		apuestaAnterior = apuestaActual;
	}
	
	private void subir(Jugador jugador) throws Exception{
		igualadas = false;
		robada = false;
		jugadorApuesta = jugador;
		apuestaAnterior = apuestaActual;
		int envite = envite(jugador, "cuantas quieres envidar?[2-40]-Ordago(-1)");
		if(envite == -1)
			throw new Exception("ORDAGO DE " + jugador.getNombre());
		apuestaActual += envite;
	}
	
	private int envite(Jugador jugador, String msg) {
		try {
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			System.out.println(jugador.getNombre() + msg);
			return Integer.parseInt(reader.readLine());
		} catch(IOException e) {
			System.out.println("Error al leer la entrada. Se vuelve a intentar");
			return envite(jugador, msg);
		}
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
	
	protected abstract void jugarPunto();
	
	protected abstract boolean greaterThan(Mano m1, Mano m2);
}
