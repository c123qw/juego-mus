package mus.command;

import mus.exceptions.OrdagoException;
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
	public boolean execute(Game game, RondaDeJuego ronda, Jugador jugador) throws OrdagoException{
		if(ronda.hayOrdago())
			throw new OrdagoException(String.format("El jugador %s se tira un órdago en %s", jugador.getNombre(), ronda.getNombre()));
		
		return ronda.ordago(jugador);
	}
}