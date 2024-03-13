package mus.command;

public abstract class NoParamsCommand extends Command {
	@Override
	public Command parse(String[] commandWords) {
		
		return this;
	}	
}
