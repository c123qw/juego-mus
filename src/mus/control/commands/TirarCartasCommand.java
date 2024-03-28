package mus.control.commands;

import java.util.ArrayList;

import mus.exceptions.CommandParseException;
import mus.exceptions.DarseMusException;
import mus.exceptions.gameObjectsExceptions.CreacionCartaException;
import mus.logic.gameobjects.Carta;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameControl;
import mus.logic.RondaDeJuego;
import mus.view.Messages;

public class TirarCartasCommand extends Command{
	private int numCartas;
	private ArrayList<Carta> cartas;
	
	@Override
	protected String getName() {
		return "Tirar";
	}

	@Override
	public String getShortcut() {		
		return "T";
	}

	@Override
	public Command parse(String[] commandWords) throws CommandParseException {
		try {
		    if(matchCommandName(commandWords[0])){
		    	if(commandWords.length == 1) 						throw new CommandParseException(String.format(Messages.MISSING_PARAM, getName()));
		    	cartas = new ArrayList<>();
		    	numCartas = Integer.parseInt(commandWords[1]);
		    	
		    	if(numCartas > 4)									throw new CommandParseException(String.format(Messages.MAX_4_CARTAS, numCartas));
		    	else if(numCartas < 0)								throw new CommandParseException(String.format(Messages.NEG_NUM_CARTAS, numCartas));
		    	else if(numCartas != 4) {
		    		if(commandWords.length - 2 != numCartas * 2) 	throw new CommandParseException(String.format(Messages.NUMERO_CARTAS_INCORRECTO, numCartas));
		    		else {
		    			for(int i = 0; i < numCartas*2; i+=2) {
				    		try {
				    			cartas.add(new Carta(commandWords[3+i], commandWords[2+i]));
				    		} catch(CreacionCartaException cce) {
				    			throw new CommandParseException(Messages.WRONG_CARD, cce);
				    		}
				    	}
		    		}
		    	}
		    	return this;
		    }
		    return null;
		} catch (NumberFormatException e) {
			throw new CommandParseException(String.format(Messages.EXPECTING_NUMBER, getName(), commandWords[1]));
		}
	}

	@Override
	public boolean execute(GameControl game, RondaDeJuego ronda, Jugador jugador) throws DarseMusException{
		return game.darseMus(jugador, numCartas, cartas);
	}
}