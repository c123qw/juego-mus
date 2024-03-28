package mus.control.commands;

import mus.exceptions.CommandParseException;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameControl;
import mus.logic.RondaDeJuego;
import mus.view.Messages;

public class EnvidarCommand extends Command{
	private static final int ENVITE_POR_DEFECTO = 2;
	
	public int envite;
	
	public EnvidarCommand() {}
	
	public EnvidarCommand(int envite) {
		this.envite = envite;
	}
	
	@Override
	protected String getName() {
		return "Envidar";
	}

	@Override
	public String getShortcut() {		
		return "E";
	}

	@Override
	public Command parse(String[] commandWords) throws CommandParseException{
		try {
		    if(matchCommandName(commandWords[0])){
		    	if(commandWords.length == 1)		envite = ENVITE_POR_DEFECTO;
		    	else if(commandWords.length == 2)	envite = Integer.parseInt(commandWords[1]);
		    	else		throw new CommandParseException(String.format(Messages.JUST_ONE_PARAM, getName(), commandWords[2]));
		    	
		    	return this;
		    }
		    return null;
		} catch (NumberFormatException e) {
			throw new CommandParseException(String.format(Messages.EXPECTING_NUMBER, getName(), commandWords[1]));
		}
	}

	@Override
	public boolean execute(GameControl game, RondaDeJuego ronda, Jugador jugador){
		return game.envidar(ronda, jugador, envite);
	}
}
