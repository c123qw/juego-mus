package mus.control.commands;

import mus.logic.gameobjects.Jugador;
import mus.logic.GameUser;
import mus.logic.RondaDeJuego;

public class CortarCommand extends NoParamsCommand{
	@Override
	protected String getName() {
		return "Cortar";
	}

	@Override
	public String getShortcut() {
		return "C";
	}

	@Override
	public boolean execute(GameUser game, RondaDeJuego ronda, Jugador jugador){
		return false; //Devuelve false porque NO quiere Mus.
	}
}
