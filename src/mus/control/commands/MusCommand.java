package mus.control.commands;

import mus.logic.gameobjects.Jugador;
import mus.logic.Game;
import mus.logic.RondaDeJuego;

public class MusCommand extends NoParamsCommand{
	@Override
	protected String getName() {
		return "Mus";
	}

	@Override
	public String getShortcut() {
		return "M";
	}

	@Override
	public boolean execute(Game game, RondaDeJuego ronda, Jugador jugador){
		return true;	//Devuelve true porque SI quiere Mus.
	}


}
