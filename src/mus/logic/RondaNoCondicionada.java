package mus.logic;

import mus.exceptions.CommandExecuteException;
import mus.exceptions.OrdagoException;
import mus.gameobjects.Equipo;
import mus.gameobjects.Jugador;

public abstract class RondaNoCondicionada extends RondaDeJuego{	
	public RondaNoCondicionada(Game game, String nombre){
		super(game, nombre);
	}
	
	public void jugar() throws Exception, CommandExecuteException, OrdagoException {
		if (enviteInicial()) {
			respuestaEnvite();
			if(robada)
				addPuntosRobados();
		}
	}
	
	public void sumarPuntos()throws Exception {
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
