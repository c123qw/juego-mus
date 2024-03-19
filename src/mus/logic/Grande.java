package mus.logic;
import mus.gameobjects.Mano;

public class Grande extends RondaNoCondicionada {
	public Grande(Game game){
		super(game, "GRANDE");
	}
	
	public boolean greaterThan(Mano m1, Mano m2) {
		return m1.puntuarGrande() > m2.puntuarGrande(); 
	}
}
