package mus.logic;

import mus.exceptions.OrdagoException;
import mus.logic.gameobjects.Equipo;
import mus.logic.gameobjects.Jugador;
import mus.view.Messages;

public abstract class RondaCondicionada extends RondaDeJuego {
	private boolean seJuega;
	private boolean seJuegaPunto;
	private boolean seSuman;
	
	public RondaCondicionada(GameRondas game, String nombre){
		super(game, nombre);
		seJuega = false;
		seSuman = false;
		seJuegaPunto = false;
	}
	
	public void jugar() throws OrdagoException {
		System.out.println(String.format(Messages.EMPIEZA_RONDA, nombre));
		if(seJuega())		jugarRonda();
		if(seJuegaPunto)	jugarPunto();
	}
	
	public void sumarPuntos() {
		System.out.println("\n" + nombre);
		if(seJuega)				addPuntosJugados();		//Se suman los puntos cuando ambas parjeas podían jugar la ronda(envites y puntos de la ronda)
		else if (seSuman)		addPuntosNoJugados();	//Se suman los puntos cuando solo una pareja podía jugar la ronda(puntos en la mano en esa ronda)
		else if(seJuegaPunto)	sumarPunto();			//Se suman los puntos cuando ninguna pareja podía jugar la ronda(en pares nada y en juego se suma el punto)
	}
	
	public boolean seJuega(){
		boolean equipo1 = false;
		boolean equipo2 = false;
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			//Jugador jugador = getJugadorAt(i);
			Jugador jugador = game.getJugador(i);
			boolean tieneRonda = tieneRonda(jugador);
			System.out.println(String.format(Messages.TIENE_RONDA, jugador.getNombre(), (tieneRonda ? " " : "no "), nombre));
			if(i % 2 == 0) equipo1 = tieneRonda | equipo1;
			else equipo2 = tieneRonda | equipo2;
		}
		seJuega = equipo1 && equipo2;
		seSuman = !seJuega && (equipo1 || equipo2);
		seJuegaPunto = !equipo1 && !equipo2;
		return seJuega;
	}
	
	private void addPuntosNoJugados() {
		Equipo mejor_equipo = null;
		for(int i = 0; i < Game.NUM_JUGADORES; i++) {
			//Jugador jugador = getJugadorAt(i);
			Jugador jugador = game.getJugador(i);
			if(tieneRonda(jugador)) {
				mejor_equipo = jugador.getEquipo();
				break;
			}
		}
		addPuntosEnPaso(mejor_equipo);
	}
	
	protected void addPuntosEnPaso(Equipo equipo) {
		int puntos = 0;
		for(int i = 0; i < Game.NUM_JUGADORES; i++) {
			//Jugador jugador = getJugadorAt(i);
			Jugador jugador = game.getJugador(i);
			if(jugador.esDe(equipo))
				puntos += puntosMano(jugador);
		}
		game.addPuntos(equipo, puntos);
	}
	
	public boolean getSeJuegaPunto() {
		return seJuegaPunto;
	}
	
	protected abstract int puntosMano(Jugador jugador);
	
	protected abstract void jugarPunto() throws OrdagoException;
	
	protected abstract void sumarPunto();
}