package mus.command;

public abstract class NoParamsCommand extends Command {
	@Override
	public Command parse(String[] commandWords) {
		if(matchCommandName(commandWords[0]))
			return this;
		return null;
	}	
}
