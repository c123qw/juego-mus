package mus.control.commands;

import mus.exceptions.CommandParseException;
import mus.exceptions.OrdagoException;
import mus.exceptions.gameObjects.TirarCartaException;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameControl;
import mus.logic.RondaDeJuego;

public abstract class Command {
	  protected abstract String getName();
	  public abstract String getShortcut();

	  public abstract Command parse(String[] commandWords) throws CommandParseException;
	  public abstract boolean execute(GameControl game, RondaDeJuego ronda, Jugador jugador) throws OrdagoException, TirarCartaException;
	  
	  protected boolean matchCommandName(String name){
		    return getShortcut().equalsIgnoreCase(name) || 
		        getName().equalsIgnoreCase(name);
	  }
}