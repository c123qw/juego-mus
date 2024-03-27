package mus.logic.gameobjects;

import mus.exceptions.AddCartaManoException;
import mus.exceptions.RecibirCartaException;
import mus.exceptions.TirarCartaException;
import mus.logic.GameUser;
import mus.view.Messages;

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
	
	public void setMano(Mano mano) {
		this.mano = new Mano(mano);
	}
	
	public int getNumCartas() {
		return mano.getNumCartas();
	}
	
	public void recibirCarta(Carta carta) throws RecibirCartaException {
		try{
			mano.add(carta);
		}catch(AddCartaManoException acme) {
			throw new RecibirCartaException(String.format(Messages.ERROR_RECIBIR_CARTA, nombre, mano, carta), acme);
		}
		
	}
	
	public void tirarCarta(Carta carta) throws TirarCartaException{
		try{
			mano.remove(carta);
		}catch(Exception e) {
			throw new TirarCartaException(String.format(Messages.ERROR_TIRAR_CARTA, nombre, mano, carta), e);
		}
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
