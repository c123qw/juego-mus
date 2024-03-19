package mus.gameobjects;

//import java.util.List;
//import java.util.ArrayList;


public class Equipo {
	private int puntuacion;
	private String nombre;
	//private List<Jugador> jugadores;
	
	public Equipo(String nombre) {
		this.puntuacion = 0;
		this.nombre = nombre;
		//this.jugadores = new ArrayList<Jugador>(2);
	}
	
	public String getNombre() {
        return nombre;
    }
	
	public int getPuntuacion() {
		return puntuacion;
	}
    
	public void addPuntos(int puntos){
        puntuacion += puntos;
    }
    
    public String toString() {
		StringBuilder e = new StringBuilder();
		e.append(nombre).append(puntuacion);
		return e.toString();
	}
}
