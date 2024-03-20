package mus.command;

import mus.gameobjects.Jugador;
import mus.logic.Game;
import mus.logic.RondaDeJuego;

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
	public Command parse(String[] commandWords) {
		try {
		    if(matchCommandName(commandWords[0])){
		    	subida = Integer.parseInt(commandWords[1]);
		    	return this;
		    }
		    return null;
		} catch (NumberFormatException e) {
		    return null;
		}
	}

	@Override
	public boolean execute(RondaDeJuego ronda, Jugador jugador) throws Exception {
		ronda.subir(jugador);
		return false;
	}

}
