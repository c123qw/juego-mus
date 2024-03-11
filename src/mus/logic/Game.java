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
    
    public void repartir() {
    	for (int i = 0; i < Mano.MAX_CARTAS_MANO; i++) {
    		for (int j = pos_mano; j < jugadores.size() + pos_mano; j++)
    			repartirCarta(jugadores.get(j));
    	}
    }
    
    public void repartirCarta(Jugador jugador) {
    	Carta carta = baraja.repartirCarta();
    	jugador.recibirCarta(carta);
    }
    
    public void actualizar(String ronda) {
		// TODO Auto-generated method stub
		
	}

	public boolean hayGanador(Equipo equipo1, Equipo equipo2){
        return equipo1.getPuntuacion() > PUNTUACION_VICTORIA || equipo2.getPuntuacion() > PUNTUACION_VICTORIA;
    }
	
	public boolean quiereMus(Jugador jugador) {
		return jugador.quiereMus();
	}
	
	public void darseMus(Jugador jugador) {
		jugador.darseMus();
	}
	
	public void addPuntos(Equipo equipo, int puntos) {
		equipo.addPuntos(puntos);
	}
	
	public void jugar() {
        while (!hayGanador(equipo1,equipo2)) {
            baraja.barajar();
            repartir();

            String[] rondas = {"grande", "chica", "pares", "juego"};
            for (String ronda : rondas) {
                if (hayGanador(equipo1, equipo2)) {
                    break;
                } else {
                    actualizar(ronda);
                }
            }
        }
        // Puedes agregar aquí cualquier acción que desees realizar después de que se determina un ganador
    }
}
