package mus.logic;
import mus.gameobjects.Mano;

public class Grande extends Ronda {
	Grande(Game game){
		super(game, "GRANDE");
	}
	
	protected int puntuar(Mano mano) {
		return mano.puntuarGrande();
	}
}
