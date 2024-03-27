package mus.logic;

import mus.exceptions.CommandExecuteException;
import mus.exceptions.OrdagoException;
import mus.exceptions.OtraException;
import mus.logic.gameobjects.Equipo;
import mus.logic.gameobjects.Jugador;
import mus.view.Messages;

public abstract class RondaNoCondicionada extends RondaDeJuego{	
	public RondaNoCondicionada(GameRondas game, String nombre){
		super(game, nombre);
	}
	
	public void jugar() throws OtraException, CommandExecuteException, OrdagoException {
		System.out.println(String.format(Messages.EMPIEZA_RONDA, nombre));
		jugarRonda();
	}
	
	public void sumarPuntos()throws OtraException {
		addPuntosJugados();
	}
	
	protected void addPuntosEnPaso(Equipo equipo) {
		if(!hayEnvite)
			game.addPuntos(equipo, 1);
	}
	
	protected boolean tieneRonda(Jugador jugador) {
		return true;
	}
}