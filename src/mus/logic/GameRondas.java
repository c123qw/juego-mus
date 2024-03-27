package mus.logic;

import java.util.List;

import mus.control.commands.Command;
import mus.exceptions.CommandExecuteException;
import mus.exceptions.OrdagoException;
import mus.logic.gameobjects.Equipo;
import mus.logic.gameobjects.Jugador;

public interface GameRondas {
	public boolean sonPareja(Jugador j1, Jugador j2);
	public int getMano();
	public Jugador getJugadorAt(int pos);

	public int getNumCartas(Jugador jugador);
	public boolean tienePares(Jugador jugador);
	public boolean tieneJuego(Jugador jugador);
	
	public void addPuntos(Equipo equipo, int puntos);
	
	public void darseMus(Jugador jugador) throws Exception, CommandExecuteException, OrdagoException;
	public void repartirCarta(Jugador jugador) throws Exception;
	
	public boolean pedirComando(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles) throws Exception, CommandExecuteException, OrdagoException;	
}
