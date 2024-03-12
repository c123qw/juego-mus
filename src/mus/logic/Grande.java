package mus.logic;
import mus.gameobjects.Mano;

public class Grande extends Ronda {
	public Grande(Game game){
		super(game, "GRANDE");
	}
	
	public int puntuar(Mano mano) {
		return mano.puntuarGrande();
	}
	
	protected boolean greaterThan(Mano m1, Mano m2) {
		return m1.puntuarGrande() > m2.puntuarGrande(); 
	}
}
