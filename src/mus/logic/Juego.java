package mus.logic;
import mus.gameobjects.*;
import java.util.ArrayList;
import java.util.List;

public class Juego {
    private Equipo equipo1;
    private Equipo equipo2;
    private Baraja baraja;
    ArrayList <Jugador> jugadores = new ArrayList<>();
    private int pos_mano;
    public static final int PUNTUACION_VICTORIA = 40;

    public Juego() {
        equipo1 = new Equipo();
        equipo2 = new Equipo();
        jugadores.add(new Jugador(equipo1, "jugador 1"));
        jugadores.add(new Jugador(equipo2, "jugador 2"));
        jugadores.add(new Jugador(equipo1, "jugador 3"));
        jugadores.add(new Jugador(equipo2, "jugador 4"));   
        baraja = new Baraja();
        pos_mano = 0;
    }
    
    public int getMano() {
    	return pos_mano;
    }
    
    public void repartir() {
    	for (int i = 0; i < Mano.MAX_CARTAS_MANO; i++) {
    		for (int j = pos_mano; j < jugadores.size() + pos_mano; j++) {
    			jugadores.get(j).recibirCarta(baraja.repartirCarta());
    		}
    	}
    }
    
    public void repartirTrasMus() {
    	for (Jugador jug : jugadores) {
    		int cartas_a_repartir = Mano.MAX_CARTAS_MANO - jug.getNumCartas();
    		for (int i = 0; i < cartas_a_repartir; i++) {
    			jug.recibirCarta(baraja.repartirCarta());
    		}
    	}
    }
    
    public boolean todos_mus() {
    	for (Jugador jug : jugadores) {
    		System.out.println(jug.getNombre() + " quieres Mus?");
    		if (!jug.quiere_mus()) {
    			return false;
    		}
    	}
    	return true;
    }
    
    public void tirar_cartas_mus() {
    	
    }
    
    public void mus(){
    	if(todos_mus()) {
    		tirar_cartas_mus();
    		repartirTrasMus();
    	}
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
    
    public void actualizar(String ronda) {
		// TODO Auto-generated method stub
		
	}

	public boolean hayGanador(Equipo equipo1, Equipo equipo2){
        return equipo1.getPuntuacion() > PUNTUACION_VICTORIA || equipo2.getPuntuacion() > PUNTUACION_VICTORIA;
    }
}
