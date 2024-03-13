package mus.command;

import mus.logic.Game;

public class SubirCommand extends Command{
	
	private int subida;
	
	public SubirCommand() {}
	
	public SubirCommand(int subida) {
		this.subida = subida;
	}
	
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
		try {
		    int x = Integer.parseInt(commandWords[1]);
		    return new SubirCommand(x);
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
