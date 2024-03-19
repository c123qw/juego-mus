package mus.command;

import mus.gameobjects.Jugador;
import mus.logic.Game;

public class VerCommand extends NoParamsCommand{
	@Override
	protected String getName() {
		return "Ver";
	}

	@Override
	public String getShortcut() {
		return "V";
	}

	@Override
	public boolean execute(Game game, Jugador jugador) {
		// TODO Auto-generated method stub
		return false;
	}

}
