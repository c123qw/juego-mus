package mus.logic.gameobjects;

import java.util.ArrayList;
import java.util.List;

import mus.control.commands.Command;
import mus.exceptions.OrdagoException;
import mus.exceptions.gameObjectsExceptions.ManoException;
import mus.exceptions.gameObjectsExceptions.RecibirCartaException;
import mus.exceptions.gameObjectsExceptions.TirarCartaException;
import mus.logic.GameUser;
import mus.logic.RondaDeJuego;
import mus.view.Messages;

public class Jugador {
	protected GameUser game;
	protected Mano mano;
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
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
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
	
	public boolean darseMus(int numCartas, ArrayList<Carta> cartas)  throws TirarCartaException{
		if(numCartas == 4)		tirarseTodas();
		Mano aux = new Mano(mano);
		try {
			for (Carta c : cartas)
				tirarCarta(c);
		} catch(TirarCartaException tce) {
			mano = aux;
			throw tce;
		}
		return true;
	}
	
	public void recibirCarta(Carta carta) throws RecibirCartaException {
		try{
			mano.add(carta);
		}catch(ManoException acme) {
			throw new RecibirCartaException(String.format(Messages.ERROR_RECIBIR_CARTA, nombre, carta), acme);
		}
	}
	
	public void tirarCarta(Carta carta) throws TirarCartaException{
		try{
			mano.remove(carta);
		}catch(ManoException e) {
			throw new TirarCartaException(String.format(Messages.ERROR_TIRAR_CARTA, nombre, carta), e);
		}
	}
	
	public void tirarseTodas() {
		for(int i = 0; i < mano.getNumCartas(); i++)
			game.anyadirMonton(mano.getCarta(i));
		mano = new Mano();
	}

	public boolean tienePares(){
		return mano.tienePares();
   	}
	
	public boolean tieneJuego(){
   		return mano.tieneJuego();
   	}
	
	public boolean quiereMus(RondaDeJuego ronda, String msg, List<Command> comandosPosibles){
		try{
			return game.pedirComando(null, this, msg, comandosPosibles);
		} catch (OrdagoException oe) {
			System.out.println("HA HABIDO ORDAGO EN MUS. RARETE LAS NALGAS DE SOFIA VERGARA" + oe);		//Esto no debería pasar nunca
			return true;
		}
	}
	
	public void tirarCartas(RondaDeJuego ronda, String msg, List<Command> comandosPosibles){
		try{
			game.pedirComando(null, this, msg, comandosPosibles);
		} catch (OrdagoException oe) {
			System.out.println("HA HABIDO ORDAGO EN MUS. RARETE LAS NALGAS DE SOFIA VERGARA" + oe);		//Esto no debería pasar nunca
		}
	}
	
	public boolean enviteInicial(RondaDeJuego ronda, String msg, List<Command> comandosPosibles) throws OrdagoException{
		return game.pedirComando(ronda, this, msg, comandosPosibles);
	}
	
	public boolean respuestaEnvite(RondaDeJuego ronda, String msg, List<Command> comandosPosibles) throws OrdagoException{
		return game.pedirComando(ronda, this, msg, comandosPosibles);
	}
	
	public String toString() {
		StringBuilder j = new StringBuilder();
		j.append(nombre).append("->").append(mano);
		return j.toString();
	}
}
