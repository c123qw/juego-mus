package mus.logic;
import mus.gameobjects.*;
import java.util.ArrayList;

public class Game {
	public static final int PUNTUACION_VICTORIA = 40;
	public static final int NUM_JUGADORES = 4;
	
    private Equipo equipo1;
    private Equipo equipo2;
    private Baraja baraja;
    ArrayList <Jugador> jugadores = new ArrayList<>();
    private int pos_mano;
    private Ronda[] rondas;

    public Game() {
        equipo1 = new Equipo("equipo 1");
        equipo2 = new Equipo("equipo 2");
        jugadores.add(new Jugador(this, equipo1, "jugador 1"));
        jugadores.add(new Jugador(this, equipo2, "jugador 2"));
        jugadores.add(new Jugador(this, equipo1, "jugador 3"));
        jugadores.add(new Jugador(this, equipo2, "jugador 4"));   
        baraja = new Baraja();
        pos_mano = 0;
    }
    
    //Métodos observadores
    public int getMano() {
    	return pos_mano;
    }
    
    public Baraja getBaraja() {
    	return baraja;
    }
    
    public ArrayList <Jugador> getJugadores(){
    	return jugadores;
    }
    
    public Jugador getJugadorAt(int i){
    	return jugadores.get(i);
    }
	
	public boolean tienePares(Jugador jugador) {
		return jugador.tienePares();
	}
	
	public boolean tieneJuego(Jugador jugador) {
		return jugador.tieneJuego();
	}
	
	public boolean sonPareja(Jugador j1, Jugador j2) {
		return j1.esParejaDe(j2);
	}
	
	public boolean hayGanador(Equipo equipo1, Equipo equipo2){
        return equipo1.getPuntuacion() > PUNTUACION_VICTORIA || equipo2.getPuntuacion() > PUNTUACION_VICTORIA;
    }
	
	//Métodos mutadores
	public void addPuntos(Equipo equipo, int puntos) {
		equipo.addPuntos(puntos);
	}
	
	private void cambiarMano() {
		pos_mano = (pos_mano + 1) % NUM_JUGADORES;
	}
    
    
    //Métodos para repartir
    public void repartir() {
    	baraja.barajar();
    	for (int i = 0; i < Mano.MAX_CARTAS_MANO; i++) {
    		for (int j = pos_mano; j < jugadores.size() + pos_mano; j++) {
    			int indice = j % jugadores.size();
    			repartirCarta(jugadores.get(indice));
    		}
    	}
    	for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt((i + pos_mano) % NUM_JUGADORES);
			jugador.getMano().ordenarMano();
		}
    }
    
    public void repartirCarta(Jugador jugador) {
    	Carta carta = baraja.repartirCarta();
    	jugador.recibirCarta(carta);
    }
    
    //Métodos para la fase de Mus
	public boolean quiereMus(Jugador jugador) {
		return jugador.quiereMus();
	}
	
	public void darseMus(Jugador jugador) {
		jugador.darseMus();
	}
	
	public void sumarPuntos() {
		for (Ronda ronda : rondas) {
        	ronda.sumarPuntos();
        	if (hayGanador(equipo1, equipo2))
        		break;
		}
	}
	public boolean todosMus() {
		for (int i = pos_mano; i < jugadores.size() + pos_mano; i++) {
			int indice = i % jugadores.size();
			if(!quiereMus(jugadores.get(indice)))
				return false;
		}
		return true;
	}
	
	public void tirarCartas() {
		for (int i = pos_mano; i >= 0; i--)
			darseMus(jugadores.get(i));
		for (int j = jugadores.size() - 1; j > pos_mano; j--)
			darseMus(jugadores.get(j));
	}
	
	public void repartirTrasMus() {
		for (int i = pos_mano; i < jugadores.size() + pos_mano; i++) {
			int indice = i % jugadores.size();
			Jugador jug = jugadores.get(indice);
			int cartas_a_repartir = Mano.MAX_CARTAS_MANO - jug.getNumCartas();
    		for (int j = 0; j < cartas_a_repartir; j++) {
    			jug.recibirCarta(baraja.repartirCarta());
    		}
		}
	}
	
	public void mus() {
		while(todosMus()) {
			//hay que tener en cuenta que si se acaban las cartas hay que barajar las tiradas y repartir esas asi que hay que guardar las cartas tiradas.
			tirarCartas();
			repartirTrasMus();
		}
	}
	
	
	
	public void addPuntos(Equipo equipo, int puntos) {
		equipo.addPuntos(puntos);
	}
	
	public void jugar() {
        while (!hayGanador(equipo1,equipo2)) {
        	cambiarMano();
            repartir();

            rondas = new Ronda[] {new Mus(this), new Grande(this), new Chica(this), new Pares(this), new Juego(this)};
            for (Ronda ronda : rondas) {
            	ronda.jugar();
                if (hayGanador(equipo1, equipo2))
                    break;
            }
            sumarPuntos();
        }
    }
}
