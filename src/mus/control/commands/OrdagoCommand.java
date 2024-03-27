package mus.control.commands;

import mus.exceptions.OrdagoException;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameControl;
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
	public boolean execute(GameControl game, RondaDeJuego ronda, Jugador jugador) throws OrdagoException{
		return game.ordago(ronda, jugador);
	}
}