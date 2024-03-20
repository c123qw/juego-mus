package mus.command;

import mus.gameobjects.Jugador;
import mus.logic.Game;
import mus.logic.RondaDeJuego;

public class OrdagoCommand extends NoParamsCommand{
	@Override
	protected String getName() {
		return "Ordago";
	}

	@Override
	public String getShortcut() {
		return "O";
	}

	@Override
	public boolean execute(RondaDeJuego ronda, Jugador jugador) {
		// TODO Auto-generated method stub
		return false;
	}
}