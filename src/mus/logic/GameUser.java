package mus.logic;

import java.util.List;

import mus.control.commands.Command;
import mus.exceptions.CommandExecuteException;
import mus.logic.gameobjects.Carta;
import mus.logic.gameobjects.Jugador;

public interface GameUser {
	public Command prompt(String msg, List<Command> availableCommands) throws Exception;
	public void tirarseTodas(Jugador jugador) throws CommandExecuteException;
    public void tirarCarta(Carta carta, Jugador jugador) throws Exception, CommandExecuteException;
    public void anyadirMonton(Carta carta);
}
