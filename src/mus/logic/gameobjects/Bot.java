package mus.logic.gameobjects;

import java.util.List;

import mus.control.commands.Command;
import mus.exceptions.OrdagoException;
import mus.logic.GameUser;
import mus.logic.RondaDeJuego;

public class Bot extends Jugador {
	public Bot(GameUser game, Equipo equipo, String nombre) {
		super(game, equipo, nombre);
	}
	
	@Override
	public boolean quiereMus(RondaDeJuego ronda, String msg, List<Command> comandosPosibles){
		return true;
	}
	
	@Override
	public void tirarCartas(RondaDeJuego ronda, String msg, List<Command> comandosPosibles){
		
	}
	
	@Override
	public boolean enviteInicial(RondaDeJuego ronda, String msg, List<Command> comandosPosibles) throws OrdagoException{
		if (ronda.getNombre().equals("GRANDE"))
			return true;
		else if (ronda.getNombre().equals("CHICA"))
			return true;
		else if (ronda.getNombre().equals("PARES"))
			return true;
		else if (ronda.getNombre().equals("JUEGO"))
			return true;
		else if (ronda.getNombre().equals("PUNTO"))
			return true;
		
		throw new Exception();
	}
	
	@Override
	public boolean respuestaEnvite(RondaDeJuego ronda, String msg, List<Command> comandosPosibles) throws OrdagoException{
		if (ronda.getNombre().equals("GRANDE"))
			return true;
		else if (ronda.getNombre().equals("CHICA"))
			return true;
		else if (ronda.getNombre().equals("PARES"))
			return true;
		else if (ronda.getNombre().equals("JUEGO"))
			return true;
		else if (ronda.getNombre().equals("PUNTO"))
			return true;
		
		throw new Exception();
	}
}
