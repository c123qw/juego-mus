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
    
    private void initBaraja() {
    	baraja = new Baraja();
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
    
    public Jugador getJugadorAt(int pos){
    	return jugadores.get((pos + pos_mano) % NUM_JUGADORES);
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
    		for (int j = 0; j < Game.NUM_JUGADORES; j++) {
    			Jugador jugador = getJugadorAt(j);
    			repartirCarta(jugador);
    		}
    	}
    	for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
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
	
	
	public void jugar() {
        while (!hayGanador(equipo1,equipo2)) {
        	cambiarMano();
        	initBaraja();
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
