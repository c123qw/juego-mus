package mus.logic.gameobjects;


import mus.exceptions.CommandExecuteException;
import mus.exceptions.OtraException;
import mus.logic.GameUser;

public class Jugador {
	private GameUser game;
	private Mano mano;
	private Equipo equipo;
	private String nombre;
	
	
	//  CONSTRUCTOR
	public Jugador(GameUser game, Equipo equipo, String nombre) {
		this.game = game;
		this.mano = new Mano();
		this.equipo = equipo;
		this.nombre = nombre;
	}

	
	
	//MÉTODOS PÚBLICOS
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
	
	public void setMano(Mano mano) throws OtraException{
		this.mano = new Mano(mano);
	}
	
	public int getNumCartas() {
		return mano.getNumCartas();
	}
	
	public void recibirCarta(Carta carta) throws OtraException {
		mano.add(carta);
	}
	
	public void tirarCarta(Carta carta) throws CommandExecuteException{
		mano.remove(carta);
	}
	
	public void tirarseTodas() {
		for(int i = 0; i < mano.getNumCartas(); i++) {
			Carta c = mano.getCarta(i);
			game.anyadirMonton(c);
		}
		mano = new Mano();
	}

	public boolean tienePares(){
		return mano.tienePares();
   	}
	
	public boolean tieneJuego(){
   		return mano.tieneJuego();
   	}
	
	public String toString() {
		StringBuilder j = new StringBuilder();
		j.append(nombre).append("->").append(mano);
		return j.toString();
	}
}
