package mus.gameobjects;

import java.util.List;
import java.util.ArrayList;


public class Equipo {
	private int puntuacion;
	private String nombre;
	private List<Jugador> jugadores;
	
	public Equipo(String nombre) {
		this.puntuacion = 0;
		this.nombre = nombre;
		this.jugadores = new ArrayList<Jugador>(2);
	}
	
	public int getPuntuacion() {
		return this.puntuacion;
	}
	
	public String getNombre() {
        return nombre;
    }

    public void setPuntos(int puntuacion){
        this.puntuacion = this.puntuacion + puntuacion;
    }
    
    public List<Jugador> getJugadores(){
        return this.jugadores;
    }
	
}
