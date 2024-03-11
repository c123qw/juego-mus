package mus.logic;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import mus.gameobjects.Jugador;

public abstract class Ronda {
	protected Game game;
	protected Jugador jugadorApuesta;
	protected int apuestaAnterior;
	protected int apuestaActual;
	protected boolean hayEnvite;
	protected boolean igualadas;
	protected boolean robada;
	
	public Ronda(Game game){
		this.game = game;
		jugadorApuesta = null;
		apuestaAnterior = 0;
		apuestaActual = 0;
		hayEnvite = false;
		igualadas = false;
		robada = false;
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
		return game.getJugadorAt((pos + getMano()) % Game.NUM_JUGADORES);
	}
	
	public Ronda jugar() {
		enviteInicial();
		if (hayEnvite) {
			respuestaEnvite();
			if(robada) 
				game.addPuntos(jugadorApuesta.getEquipo(), apuestaAnterior);
		}
		return this;
	}
	
	protected void enviteInicial() {
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = game.getJugadorAt(i);
			String accion = elegirAccion(jugador, "que quieres hacer?(PASO(P)-ENVIDO(E)");
			if(accion == "E") {
				envidar(jugador);
				break;
			}
		}
	}
	
	protected void respuestaEnvite() {
		while(!igualadas || !robada) {
			robada = true;
			for (int i = 0; i < Game.NUM_JUGADORES; i++) {
				Jugador jugador = getJugadorAt(i);
				if(!jugador.esParejaDe(jugadorApuesta)) {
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
	
	protected void envidar(Jugador jugador) {
		apuestaAnterior = 1;
		apuestaActual += envite(jugador, "cuantas quieres envidar?[0-40]-Ordago(-1)");
		jugadorApuesta = jugador;
		hayEnvite = true;
	}
	
	protected void ver() {
		igualadas = true;
		robada = false;
		apuestaAnterior = apuestaActual;
	}
	
	protected void subir(Jugador jugador) {
		igualadas = false;
		robada = false;
		apuestaAnterior = apuestaActual;
		apuestaActual += envite(jugador, "cuantas quieres subir?[0-40]-Ordago(-1)");
		jugadorApuesta = jugador;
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
}
