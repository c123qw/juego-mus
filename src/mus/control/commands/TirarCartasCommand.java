package mus.control.commands;

import java.util.ArrayList;

import mus.exceptions.CommandExecuteException;
import mus.exceptions.CommandParseException;
import mus.logic.gameobjects.Carta;
import mus.logic.gameobjects.Mano;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameUser;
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
	public Command parse(String[] commandWords) throws Exception, CommandParseException {
		try {
		    if(matchCommandName(commandWords[0])){
		    	if(commandWords.length == 1) 		throw new CommandParseException(String.format(Messages.MISSING_PARAM, getName()));
		    	cartas = new ArrayList<>();
		    	numCartas = Integer.parseInt(commandWords[1]);
		    	if(numCartas > 4)	throw new CommandParseException(String.format(Messages.MAX_4_CARTAS, numCartas));
		    	if(numCartas != 4) {
			    	for(int i = 0; i < numCartas*2; i+=2)
			    		cartas.add(new Carta(commandWords[3+i], commandWords[2+i]));
		    		
		    	}
		    	return this;
		    }
		    return null;
		} catch (NumberFormatException e) {
			throw new CommandParseException(String.format(Messages.EXPECTING_NUMBER, getName(), commandWords[1]));
		}
	}

	@Override
	public boolean execute(GameUser game, RondaDeJuego ronda, Jugador jugador) throws Exception, CommandExecuteException{
		if(numCartas == 4)		game.tirarseTodas(jugador);
		Mano aux = new Mano(jugador.getMano());
		try {
			for (Carta c : cartas)
				game.tirarCarta(c, jugador);
		} catch(CommandExecuteException cee) {
			game.setMano(jugador, aux);
			System.out.println(cee.getMessage());
			throw new CommandExecuteException();
		}
		return true;
	}
}
