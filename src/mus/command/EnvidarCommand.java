package mus.command;

import mus.exceptions.OrdagoException;
import mus.gameobjects.Jugador;
import mus.logic.Game;
import mus.logic.RondaDeJuego;

public class EnvidarCommand extends Command{
	private static int enviteInicial = 2;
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
	public Command parse(String[] commandWords) {
		try {
		    if(matchCommandName(commandWords[0])){
		    	if(commandWords.length == 1)
		    		envite = enviteInicial;
		    	else
		    		envite = Integer.parseInt(commandWords[1]);
		    	return new EnvidarCommand(envite);
		    }
		    return null;
		} catch (NumberFormatException e) {
		    return null;
		}
	}

	@Override
	public boolean execute(Game game, RondaDeJuego ronda, Jugador jugador) throws OrdagoException{
		return ronda.envidar(jugador, envite);
	}
}
