package mus.command;

import mus.gameobjects.Jugador;
import mus.logic.Game;
import mus.logic.Ronda;
import mus.logic.RondaDeJuego;

public abstract class Command {
	  protected abstract String getName();
	  public abstract String getShortcut();

	  public abstract Command parse(String[] commandWords);
	  
	  public abstract boolean execute(RondaDeJuego ronda, Jugador jugador) throws Exception;
	  
	  protected boolean matchCommandName(String name){
		    return getShortcut().equalsIgnoreCase(name) || 
		        getName().equalsIgnoreCase(name);
	  }
}
