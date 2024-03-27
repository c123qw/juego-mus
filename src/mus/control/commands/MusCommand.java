package mus.control.commands;

import mus.logic.gameobjects.Jugador;
import mus.logic.GameControl;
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
	public boolean execute(GameControl game, RondaDeJuego ronda, Jugador jugador){
		return game.mus();
	}
}
