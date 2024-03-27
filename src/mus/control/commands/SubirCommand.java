package mus.control.commands;

import mus.exceptions.CommandParseException;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameControl;
import mus.logic.RondaDeJuego;
import mus.view.Messages;

public class SubirCommand extends Command{
	private int subida;
	
	@Override
	protected String getName() {
		return "Subir";
	}

	@Override
	public String getShortcut() {
		return "S";
	}

	@Override
	public Command parse(String[] commandWords) throws CommandParseException {
		try {
		    if(matchCommandName(commandWords[0])){
		    	if(commandWords.length == 1) 		throw new CommandParseException(String.format(Messages.MISSING_PARAM, getName()));
		    	else if (commandWords.length == 2)	subida = Integer.parseInt(commandWords[1]);
		    	else								throw new CommandParseException(String.format(Messages.JUST_ONE_PARAM, getName(), commandWords[2]));
		    	
		    	return this;
		    }
		    return null;
		} catch (NumberFormatException e) {
			throw new CommandParseException(String.format(Messages.EXPECTING_NUMBER, getName(), commandWords[1]));
		}
	}

	@Override
	public boolean execute(GameControl game, RondaDeJuego ronda, Jugador jugador){
		return game.subir(ronda, jugador, subida);
	}
}