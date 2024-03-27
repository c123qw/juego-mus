package mus.control.commands;

import mus.exceptions.OrdagoException;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameUser;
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
	public boolean execute(GameUser game, RondaDeJuego ronda, Jugador jugador) throws OrdagoException{
		return ronda.ordago(jugador);
	}
}