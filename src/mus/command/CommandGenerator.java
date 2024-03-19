package mus.command;

import mus.exceptions.*;
import java.util.List;

import mus.view.Messages;

public class CommandGenerator {
	private List<Command> availableCommands;
	
	public CommandGenerator(List<Command> commands){
		availableCommands = commands;
	}

	 public Command parse(String[] commandWords) throws CommandParseException {		
		Command command = null;
		for (Command c: availableCommands) {
			if(c.parse(commandWords) != null)
				command = c.parse(commandWords);
		}
		if (command == null)	throw new CommandParseException(Messages.UNKNOWN_COMMAND);
		
		return command;
	}
}
