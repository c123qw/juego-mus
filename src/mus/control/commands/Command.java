package mus.control.commands;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameControl;
import mus.logic.Ronda;

public abstract class Command {
	  public abstract String getName();
	  public abstract String getShortcut();

	  public abstract Node parse(Parent root, VBox vbox, Command c, GameControl game, Ronda ronda, Jugador jugador);
	  public abstract void execute(GameControl game, Ronda ronda, Jugador jugador);
	  
	  protected boolean matchCommandName(String name){
		    return getShortcut().equalsIgnoreCase(name) || 
		        getName().equalsIgnoreCase(name);
	  }
}