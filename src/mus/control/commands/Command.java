package mus.control.commands;

import mus.exceptions.CommandExecuteException;
import mus.exceptions.CommandParseException;
import mus.exceptions.OrdagoException;
import mus.exceptions.OtraException;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameControl;
import mus.logic.RondaDeJuego;

public abstract class Command {
	  protected abstract String getName();
	  public abstract String getShortcut();

	  public abstract Command parse(String[] commandWords) throws OtraException, CommandParseException;
	  public abstract boolean execute(GameControl game, RondaDeJuego ronda, Jugador jugador) throws OtraException, CommandExecuteException, OrdagoException;
	  
	  protected boolean matchCommandName(String name){
		    return getShortcut().equalsIgnoreCase(name) || 
		        getName().equalsIgnoreCase(name);
	  }
}