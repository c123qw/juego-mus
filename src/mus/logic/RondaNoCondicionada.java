package mus.logic;

import mus.gameobjects.Equipo;
import mus.gameobjects.Jugador;

public abstract class RondaNoCondicionada extends RondaDeJuego{	
	public RondaNoCondicionada(Game game, String nombre){
		super(game, nombre);
	}
	
	protected boolean seJuega() {return true;}
	
	protected boolean tieneRonda(Jugador jugador) {return true;}
	
	protected void sumarPunto() {}
	
	protected void addPuntosEnPaso(Equipo equipo) {
		if(!hayEnvite)
			game.addPuntos(equipo, 1);
	}
	
	protected  void jugarPunto() {}
}
