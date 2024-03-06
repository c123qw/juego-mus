package gameobjects;

public class Equipo {
	private int puntuacion;
	
	public Equipo() {
		puntuacion = 0;
	}
	
	public int getPuntuacion() {
		return this.puntuacion;
	}

    	public void setPuntos(int puntuacion){
        	this.puntuacion = this.puntuacion + puntuacion;
    	}
	
}
