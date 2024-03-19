package mus.command;

import mus.gameobjects.Jugador;
import mus.logic.Game;

public abstract class Command {
	  protected abstract String getName();
	  public abstract String getShortcut();

	  public abstract Command parse(String[] commandWords);
	  
	  public abstract boolean execute(Game game, Jugador jugador);
	  
	  protected boolean matchCommandName(String name){
		    return getShortcut().equalsIgnoreCase(name) || 
		        getName().equalsIgnoreCase(name);
	  }
}
