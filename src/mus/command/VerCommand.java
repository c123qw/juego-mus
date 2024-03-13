package mus.command;

import mus.logic.Game;

public class VerCommand extends NoParamsCommand{

	@Override
	protected String getName() {
		return "Ver";
	}

	@Override
	protected String getShortcut() {
		return "V";
	}

	@Override
	public boolean execute(Game game) {
		// TODO Auto-generated method stub
		return false;
	}

}
