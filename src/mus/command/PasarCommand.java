package mus.command;

import mus.gameobjects.Jugador;
import mus.logic.Game;

public class PasarCommand extends NoParamsCommand{		
	@Override
	protected String getName() {
		return "Pasar";
	}
	
	@Override
	public String getShortcut() {		
		return "P";
	}

	@Override
	public boolean execute(Game game, Jugador jugador) {
		// TODO Auto-generated method stub
		return false;
	}

}
