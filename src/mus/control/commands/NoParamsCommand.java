package mus.control.commands;

import mus.exceptions.CommandParseException;
import mus.view.Messages;

public abstract class NoParamsCommand extends Command {
	@Override
	public Command parse(String[] commandWords) throws CommandParseException{
		if(matchCommandName(commandWords[0]))
			if(commandWords.length > 1)		throw new CommandParseException(String.format(Messages.NO_PARAMS, getName(), commandWords[1]));
			else 	return this;
		return null;
	}	
}