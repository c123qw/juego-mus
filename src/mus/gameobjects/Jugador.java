package mus.gameobjects;

import mus.command.Command;
import mus.exceptions.OrdagoException;
import mus.logic.Game;
import mus.logic.Mus;

public class Jugador {
	private Game game;
	private Mano mano;
	private Equipo equipo;
	private String nombre;
	
	public Jugador(Game game, Equipo equipo, String nombre) {
		this.game = game;
		this.mano = new Mano();
		this.equipo = equipo;
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}
	
	public Equipo getEquipo() {
		return equipo;
	}
	
	public boolean esDe(Equipo equipo) {
		return this.equipo.equals(equipo);
	}
	
	public boolean esParejaDe(Jugador jugador) {
		return equipo.getNombre() == jugador.getEquipo().getNombre();
	}
	
	public Mano getMano() {
		return mano;
	}
	
	public int getNumCartas() {
		return mano.getNumCartas();
	}
	
	public void recibirCarta(Carta carta) {
		mano.add(carta);
	}
	
	public void tirarCarta(Carta carta) {
		mano.remove(carta);
	}
	
	public void tirarseCartas() {
		mano = new Mano();
	}

	public boolean tienePares(){
        	return mano.tienePares();
   	}
	
	public boolean tieneJuego(){
   		return mano.tieneJuego();
   	}

	public boolean quiereMus() throws OrdagoException{
		Command c = game.prompt(nombre + " Quieres darte mus? ([M]us/[C]ortar)", Mus.availableCommands);
		return c.execute(game, null, this);
	}
	
	public void darseMus() throws OrdagoException {
		Command c = game.prompt(nombre + " Que cartas quieres tirar? ([T]irar [NumCartas] [C1] [C2] [C3] [C4] (Formato cartas 4 oros -> 4O))", Mus.tirarCartas);
		c.execute(game, null, this);
	}
	
	public String toString() {
		StringBuilder j = new StringBuilder();
		j.append(nombre).append("->").append(mano);
		return j.toString();
	}
}
