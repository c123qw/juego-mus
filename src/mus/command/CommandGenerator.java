package mus.command;

import mus.exceptions.*;
import java.util.Arrays;
import java.util.List;

import mus.view.Messages;

public class CommandGenerator {

	private static final List<Commands> availableCommands = Arrays.asList();

	 public static Commands parse(String[] commandWords) throws CommandParseException {		
		Commands command = null;
		for (Commands c: availableCommands) {
			if(c.parse(commandWords)!= null)
				command = c.parse(commandWords);
		} 
		if (command == null) {
            throw new CommandParseException(Messages.UNKNOWN_COMMAND);
        }
		return command;
	}
		
	public static String commandHelp() {
		StringBuilder commands = new StringBuilder();	
		for (Commands c: availableCommands) {
			commands.append(c.helpText());
		}
		return commands.toString();
	}

}
