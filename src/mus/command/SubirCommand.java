package mus.command;

import mus.logic.Game;

public class SubirCommand extends Command{

	@Override
	protected String getName() {
		return "Subir";
	}

	@Override
	protected String getShortcut() {
		return "S";
	}

	@Override
	public Command parse(String[] commandWords) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean execute(Game game) {
		// TODO Auto-generated method stub
		return false;
	}

}
