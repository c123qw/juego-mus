package mus.command;

import mus.logic.Game;

public class EnvidarCommand extends Command{

	@Override
	protected String getName() {
		return "Envidar";
	}

	@Override
	protected String getShortcut() {		
		return "E";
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
