package mus.control.commands;

import mus.logic.gameobjects.Jugador;
import mus.logic.GameControl;
import mus.logic.RondaDeJuego;

public class PasarCommand extends NoParamsCommand{		
	@Override
	protected String getName() {
		return "Pasar";
	}
	
	@Override
	public String getShortcut() {		
		return "P";
	}

	@Override
	public boolean execute(GameControl game, RondaDeJuego ronda, Jugador jugador){
		return game.pasar();
	}

}
