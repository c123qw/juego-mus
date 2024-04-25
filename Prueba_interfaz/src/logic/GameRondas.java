package mus.logic;

import java.util.List;

import mus.control.commands.Command;
import mus.exceptions.OrdagoException;
import mus.exceptions.RepartirCartaException;
import mus.logic.gameobjects.Equipo;
import mus.logic.gameobjects.Jugador;

public interface GameRondas {
	public boolean sonPareja(Jugador j1, Jugador j2);
	public int getMano();
	public Jugador getJugadorAt(int pos);
	public Jugador getJugador(int pos);


	public int getNumCartas(Jugador jugador);
	public boolean tienePares(Jugador jugador);
	public boolean tieneJuego(Jugador jugador);
	
	public void addPuntos(Equipo equipo, int puntos);
	
	public void repartirCarta(Jugador jugador) throws RepartirCartaException;
	
	public boolean quiereMus(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles);
	public void tirarCartas(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles);
	public boolean enviteInicial(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles) throws OrdagoException;
	public boolean respuestaEnvite(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles) throws OrdagoException;
}