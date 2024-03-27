package mus.control.commands;

import mus.exceptions.OrdagoException;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameUser;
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
	public boolean execute(GameUser game, RondaDeJuego ronda, Jugador jugador) throws OrdagoException{
		return ronda.ver(jugador);
	}

}
