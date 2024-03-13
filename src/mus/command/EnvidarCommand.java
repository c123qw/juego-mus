package mus.command;

import mus.logic.Game;

public class EnvidarCommand extends Command{
	
	private int envite;
	
	public EnvidarCommand() {}
	
	public EnvidarCommand(int envite) {
		this.envite = envite;
	}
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
		try {
		    int x = Integer.parseInt(commandWords[1]);
		    return new EnvidarCommand(x);
		} catch (NumberFormatException e) {
		    return null;
		}
	}

	@Override
	public boolean execute(Game game) {
		// TODO Auto-generated method stub
		return false;
	}

}
