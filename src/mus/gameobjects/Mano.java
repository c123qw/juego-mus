package mus.gameobjects;

import java.util.List;
import java.util.ArrayList;

public class Mano {
	private List<Carta> mano;
	public static final int MAX_CARTAS_MANO = 4;
	
	public Mano() {
		mano = new ArrayList<>();
	}
	
	public int getNumCartas() {
		return mano.size();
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
	
	public boolean tienePares() {
		for (int i = 0; i < mano.size() - 1; i++) {
            for (int j = i + 1; j < mano.size(); j++) {
                if (mano.get(i).getValor() == mano.get(j).getValor()) {
                    return true;
                }
            }
        }
        return false;
	}
	
	public boolean tieneJuego() {
		int suma = 0;
		for(Carta carta : mano) {
			suma += carta.getValor();
		}
		if (suma >= 31) {
			return true;
		}
		else {
			return false;
		}
	}
}