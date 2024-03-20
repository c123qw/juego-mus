package mus.command;

import mus.gameobjects.Jugador;
import mus.logic.Game;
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
	public boolean execute(RondaDeJuego ronda, Jugador jugador) {
		// TODO Auto-generated method stub
		return false;
	}
}
