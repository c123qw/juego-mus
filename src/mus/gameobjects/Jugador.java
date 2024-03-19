package mus.gameobjects;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import mus.logic.Game;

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
	
	private void tirarCarta(Carta carta) {
		mano.remove(carta);
	}

	public boolean tienePares(){
        	return mano.tienePares();
   	}
	
	public boolean tieneJuego(){
   		return mano.tieneJuego();
   	}

	public boolean quiereMus() {
		try {
			System.out.println(nombre + " Quieres darte mus?");
			BufferedReader reader =  new BufferedReader(new InputStreamReader(System.in));
			if(reader.readLine().equals("SI"))
				return true;
			else
				return false;
		} catch(IOException e) {
			System.out.println("Se produjo excepcion leyendo la entrada. Se intentará otra vez");
			return quiereMus();
		}
	}
	
	public void darseMus() {
		try {
			System.out.println(nombre + " Cuantas cartas quieres tirar?");
			BufferedReader reader =  new BufferedReader(new InputStreamReader(System.in));
			for (int i = 0; i < Integer.parseInt(reader.readLine()); i++) {
				System.out.println(nombre + " Tiras la carta: (Ejemplo para tirar 4 oros: 4O)");
				Carta c = Carta.toCarta(reader.readLine());
				tirarCarta(c);
				game.anyadirMonton(c);
			}
		} catch(IOException e) {
			System.out.println("Se produjo excepcion leyendo la entrada.");
		}
	}
	
	public String toString() {
		StringBuilder j = new StringBuilder();
		j.append(nombre).append("->").append(mano);
		return j.toString();
	}
}
