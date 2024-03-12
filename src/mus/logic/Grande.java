package mus.logic;
import mus.gameobjects.Mano;

public class Grande extends Ronda {
	public Grande(Game game){
		super(game, "GRANDE");
	}
	
	public int puntuar(Mano mano) {
		return mano.puntuarGrande();
	}
}
