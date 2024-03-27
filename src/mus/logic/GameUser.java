package mus.logic;

import mus.exceptions.CommandExecuteException;
import mus.exceptions.TirarCartaException;
import mus.logic.gameobjects.Carta;
import mus.logic.gameobjects.Jugador;
import mus.logic.gameobjects.Mano;

public interface GameUser {
	public void tirarseTodas(Jugador jugador) throws CommandExecuteException;
    public void tirarCarta(Carta carta, Jugador jugador) throws TirarCartaException;
    public void anyadirMonton(Carta carta);
    public void setMano(Jugador jugador, Mano mano);
}