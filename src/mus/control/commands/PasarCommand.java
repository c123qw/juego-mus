package mus.control.commands;

import mus.logic.gameobjects.Jugador;
import mus.logic.GameUser;
import mus.logic.RondaDeJuego;

public class PasarCommand extends NoParamsCommand{		
	@Override
	protected String getName() {
		return "Pasar";
	}
	
	@Override
	public String getShortcut() {		
		return "P";
	}

	@Override
	public boolean execute(GameUser game, RondaDeJuego ronda, Jugador jugador){
		return false;	//Devuelve false porque no hace envite inicial ni responde al envite inicial
	}

}
