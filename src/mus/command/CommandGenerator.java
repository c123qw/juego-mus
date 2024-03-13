package mus.command;

import mus.exceptions.*;
import java.util.Arrays;
import java.util.List;

import mus.view.Messages;

public class CommandGenerator {

	private static final List<Command> availableCommands = Arrays.asList(
		new EnvidarCommand(),
		new SubirCommand(),
		new VerCommand(),
		new MusCommand(),
		new OrdagoCommand());

	 public static Command parse(String[] commandWords) throws CommandParseException {		
		Command command = null;
		for (Command c: availableCommands) {
			if(c.parse(commandWords)!= null)
				command = c.parse(commandWords);
		} 
		if (command == null) {
            throw new CommandParseException(Messages.UNKNOWN_COMMAND);
        }
		return command;
	}
		

}
