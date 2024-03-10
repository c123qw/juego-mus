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
    	private int juego;
	
	public Jugador(Game game, Equipo equipo, String nombre) {
		this.game = game;
		this.mano = new Mano();
		this.equipo = equipo;
		this.nombre = nombre;
	}
	
	public void setMano() {
	    this.mano = new Mano();
	}

	public Mano getMano() {
		return this.mano;
	}
	
	public int getNumCartas() {
		return mano.getNumCartas();
	}
	
	public String getNombre() {
		return nombre;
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
    
	public void setJuego(){
		int juegoActual = 0;
    	for(int i = 0; i < 4; i++){

        		if (this.mano.getMano().get(i).getValor() >= 10){
            		juegoActual = juegoActual + 10;
        		}
        		else {
            		juegoActual = juegoActual + this.mano.getMano().get(i).getValor();
        		}
    	}

    	this.juego = juegoActual;
	}

	public int getJuego(){
    	return this.juego;
	}

	public String mostrarMano(){
    	int numCarta = 0;
    	String s = "- Mano de " + this.nombre + ": ";
    	for(int i = 0; i < this.mano.getMano().size(); i++){
        		numCarta = numCarta + 1;
        		s = s + numCarta + ":" + this.mano.getMano().get(i).mostrarCarta();
    	}
    	s = s + "";
    	return s;
	}

	public boolean quiereMus() {
		try {
			System.out.println(nombre + " Quieres darte mus?");
			BufferedReader reader =  new BufferedReader(new InputStreamReader(System.in));
			if(reader.readLine() == "SI")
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
				System.out.println(nombre + " Tiras la carta:");
				Carta c = Carta.toCarta(reader.readLine());
				tirarCarta(c);
				recibirCarta(game.getBaraja().repartirCarta());
			}
		} catch(IOException e) {
			System.out.println("Se produjo excepcion leyendo la entrada.");
		}
	}
}
