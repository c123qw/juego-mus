package mus.control.commands;

import mus.exceptions.OrdagoException;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameControl;
import mus.logic.RondaDeJuego;

public class VerCommand extends NoParamsCommand{
	@Override
	protected String getName() {
		return "Ver";
	}

	@Override
	public String getShortcut() {
		return "V";
	}

	@Override
	public boolean execute(GameControl game, RondaDeJuego ronda, Jugador jugador) throws OrdagoException{
		return game.ver(ronda, jugador);
	}
}
