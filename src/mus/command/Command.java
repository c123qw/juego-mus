package mus.command;

import mus.exceptions.OrdagoException;
import mus.gameobjects.Jugador;
import mus.logic.Game;
import mus.logic.RondaDeJuego;

public abstract class Command {
	  protected abstract String getName();
	  public abstract String getShortcut();

	  public abstract Command parse(String[] commandWords);
	  public abstract boolean execute(Game game, RondaDeJuego ronda, Jugador jugador) throws OrdagoException;
	  
	  protected boolean matchCommandName(String name){
		    return getShortcut().equalsIgnoreCase(name) || 
		        getName().equalsIgnoreCase(name);
	  }
}
