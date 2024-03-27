package mus.control.commands;

import mus.exceptions.CommandExecuteException;
import mus.exceptions.CommandParseException;
import mus.exceptions.OrdagoException;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameUser;
import mus.logic.RondaDeJuego;

public abstract class Command {
	  protected abstract String getName();
	  public abstract String getShortcut();

	  public abstract Command parse(String[] commandWords) throws Exception, CommandParseException;
	  public abstract boolean execute(GameUser game, RondaDeJuego ronda, Jugador jugador) throws Exception, CommandExecuteException, OrdagoException;
	  
	  protected boolean matchCommandName(String name){
		    return getShortcut().equalsIgnoreCase(name) || 
		        getName().equalsIgnoreCase(name);
	  }
}