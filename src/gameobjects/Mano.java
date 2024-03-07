package gameobjects;

import java.util.List;
import java.util.ArrayList;

public class Mano {
	private List<Carta> mano;
	public static final int MAX_CARTAS_MANO = 4
	
	public Mano() {
		mano = new ArrayList<>();
	}
	
	public void add(Carta carta) {
		if (mano.size() < MAX_CARTAS_MANO) {
			mano.add(carta);
		}
		else {
			System.out.println("El jugador ya tiene 4 cartas");
		}
	}
	
	public void remove(Carta carta) {
		if(mano.size() > 0) {
			mano.remove(carta);
		}
		else {
			System.out.println("Al jugador no le quedan cartas");
		}
	}
}
