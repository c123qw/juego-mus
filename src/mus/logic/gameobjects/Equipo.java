package mus.logic.gameobjects;

public class Equipo {
	private int puntuacion;
	private String nombre;
	
	public Equipo(String nombre) {
		this.puntuacion = 0;
		this.nombre = nombre;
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
		e.append(nombre).append(": " + puntuacion);
		return e.toString();
	}
}
