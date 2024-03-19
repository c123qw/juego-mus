package mus.command;

import mus.gameobjects.Jugador;
import mus.logic.Game;

public class EnvidarCommand extends Command{
	private int envite;
	
	@Override
	protected String getName() {
		return "Envidar";
	}

	@Override
	public String getShortcut() {		
		return "E";
	}

	@Override
	public Command parse(String[] commandWords) {
		try {
		    if(matchCommandName(commandWords[0])){
		    	envite = Integer.parseInt(commandWords[1]);
		    	return this;
		    }
		    return null;
		} catch (NumberFormatException e) {
		    return null;
		}
	}

	@Override
	public boolean execute(Game game, Jugador jugador) {
		// TODO Auto-generated method stub
		return false;
	}

}
