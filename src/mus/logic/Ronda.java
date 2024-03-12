package mus.logic;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import mus.gameobjects.Equipo;
import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;

public abstract class Ronda {
	protected Game game;
	protected Jugador jugadorApuesta;
	protected String nombre;
	protected int apuestaAnterior;
	protected int apuestaActual;
	protected boolean hayEnvite;
	protected boolean igualadas;
	protected boolean robada;
	protected boolean seJuega;
	
	public Ronda(Game game, String nombre){
		this.game = game;
		this.nombre = nombre;
		jugadorApuesta = null;
		apuestaAnterior = 0;
		apuestaActual = 0;
		hayEnvite = false;
		igualadas = false;
		robada = false;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public int getApuestaActual() {
		return apuestaActual;
	}
	
	public int getApuestaAnterior() {
		return apuestaAnterior;
	}
	
	public Jugador getJugadorApuesta() {
		return jugadorApuesta;
	}
	
	public boolean hayEnvite() {
		return hayEnvite;
	}
	
	public boolean igualadas() {
		return igualadas;
	}
	
	public boolean robada() {
		return robada;
	}
	
	public int getMano() {
		return game.getMano();
	}
	
	public Jugador getJugadorAt(int pos) {
		return game.getJugadorAt(pos);
	}
	
	private void addPuntosRobados() {
		game.addPuntos(jugadorApuesta.getEquipo(), apuestaAnterior);
	}
	
	private void addPuntos(Equipo equipo) {
		game.addPuntos(equipo, apuestaActual);
	}
	
	public boolean jugar() {
		System.out.println("###############    COMIENZA LA RONDA DE " + nombre + "    ###############");
		if(seJuega()) {
			try {
				enviteInicial();
				if (hayEnvite) {
					respuestaEnvite();
					if(robada) 
						addPuntosRobados();
				}
			} catch(Exception e) {
				apuestaActual = 40;
				sumarPuntos();
			}
			return true;
		}
		return false;
	}
	
	public void sumarPuntos() {
		Mano mejor_mano = null;
		Equipo mejor_equipo = null;
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			if(greaterThan(jugador.getMano(), mejor_mano)) {
				mejor_mano = jugador.getMano();
				mejor_equipo = jugador.getEquipo();
			}
		}
		addPuntos(mejor_equipo);
	}
	
	protected void enviteInicial() throws Exception {
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			if(tieneRonda(jugador)) {
				String accion = elegirAccion(jugador, "que quieres hacer?(PASO(P)-ENVIDO(E)");
				if(accion == "E") {
					envidar(jugador);
					break;
				}
			}
		}
	}
	
	protected void respuestaEnvite() throws Exception{
		while(!igualadas || !robada) {
			robada = true;
			for (int i = 0; i < Game.NUM_JUGADORES; i++) {
				Jugador jugador = getJugadorAt(i);
				if(tieneRonda(jugador) && !game.sonPareja(jugador, jugadorApuesta)) {
					String accion = elegirAccion(jugador, "Ves(V), subes(S) o pasas(P)?");
					if (accion == "V") {
						ver();
						break;
					}
					else if (accion == "S") {
						subir(jugador);
						break;
					}
				}
			}	
		}
	}
	
	protected String elegirAccion(Jugador jugador, String msg) {
		try {
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			System.out.println(jugador.getNombre() + msg);
			return reader.readLine();
			
		} catch(IOException e) {
			System.out.println("Error al leer la entrada. Se vuelve a intentar");
			return elegirAccion(jugador, msg);
		}
	}
	
	protected void envidar(Jugador jugador) throws Exception {
		hayEnvite = true;
		apuestaAnterior = 1;
		jugadorApuesta = jugador;
		int envite = envite(jugador, "cuantas quieres envidar?[2-40]-Ordago(-1)");
		if(envite == -1)
			throw new Exception("ORDAGO DE " + jugador.getNombre());
		apuestaActual += envite;
	}
	
	protected void ver() {
		igualadas = true;
		robada = false;
		apuestaAnterior = apuestaActual;
	}
	
	protected void subir(Jugador jugador) throws Exception{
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
	
	protected boolean seJuega() {return true;}
	public boolean tieneRonda(Jugador jugador) {return true;}
	protected boolean greaterThan(Mano m1, Mano m2) {return true;}
	
	protected int puntuar(Mano mano) {return -1;}
}
