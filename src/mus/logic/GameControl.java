package mus.logic;

import java.util.ArrayList;

import mus.exceptions.OtraException;
import mus.logic.gameobjects.Carta;
import mus.logic.gameobjects.Jugador;

public interface GameControl {
	public void jugar() throws OtraException;
	
	public boolean mus();
	public boolean cortar();
	
	public boolean darseMus(Jugador jugador, int numCartas, ArrayList<Carta> cartas);
	
	public boolean pasar();
	public boolean envidar(RondaDeJuego ronda, Jugador jugador, int envite);
	public boolean subir(RondaDeJuego ronda, Jugador jugador, int subida);
	public boolean ver(RondaDeJuego ronda, Jugador jugador);
	public boolean ordago(RondaDeJuego ronda, Jugador jugador);
}
