package mus.logic;

import java.util.ArrayList;
import java.util.List;

import mus.control.commands.Command;
import mus.exceptions.DarseMusException;
import mus.exceptions.OrdagoException;
import mus.logic.gameobjects.Carta;
import mus.logic.gameobjects.Jugador;

public interface GameUser {
    public void anyadirMonton(Carta carta);
    public boolean pedirComando(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles) throws OrdagoException;
    public boolean cortar();
    public boolean mus();
    public boolean darseMus(Jugador jugador, int numCartas, ArrayList<Carta> cartas) throws DarseMusException;
    public boolean pasar();
	public boolean envidar(RondaDeJuego ronda, Jugador jugador, int envite);
	public boolean subir(RondaDeJuego ronda, Jugador jugador, int subida);
	public boolean ver(RondaDeJuego ronda, Jugador jugador) throws OrdagoException;
	public boolean ordago(RondaDeJuego ronda, Jugador jugador) throws OrdagoException;
}