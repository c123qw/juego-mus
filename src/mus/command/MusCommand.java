package mus.command;

import mus.logic.Game;

public class MusCommand extends Command{

	@Override
	protected String getName() {
		return "Mus";
	}

	@Override
	protected String getShortcut() {
		return "M";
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
