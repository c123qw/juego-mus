package mus.control.commands;

import mus.exceptions.*;
import java.util.List;

import mus.view.Messages;

public class CommandGenerator {
	private List<Command> availableCommands;
	
	public CommandGenerator(List<Command> commands){
		availableCommands = commands;
	}

	 public Command parse(String[] commandWords) throws OtraException, CommandParseException {		
		Command command = null;
		for (Command c: availableCommands) {
			command = c.parse(commandWords);
			if(command != null)
				break;
		}
		if (command == null)	throw new CommandParseException(Messages.COMANDO_DESCONOCIDO);
		
		return command;
	}
}