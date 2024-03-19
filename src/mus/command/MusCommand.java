package mus.command;

import mus.gameobjects.Jugador;
import mus.logic.Game;

public class MusCommand extends NoParamsCommand{
	@Override
	protected String getName() {
		return "Mus";
	}

	@Override
	public String getShortcut() {
		return "M";
	}

	@Override
	public boolean execute(Game game, Jugador jugador) {
		// TODO Auto-generated method stub
		return false;
	}


}
