package mus.gameobjects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Mano {
	private ArrayList<Carta> mano;
	public static final int MAX_CARTAS_MANO = 4;
	
	public Mano() {
		mano = new ArrayList<Carta>(4);
	}

	public ArrayList<Carta> getMano(){
		return mano;
	}
	
	public int getNumCartas() {
		return mano.size();
	}
	
	public void add(Carta carta) {
		if (mano.size() < MAX_CARTAS_MANO)
			mano.add(carta);
		else
			System.out.println("El jugador ya tiene 4 cartas");
	}
	
	public void remove(Carta carta) {
		if(mano.size() > 0)
			mano.remove(carta);
		else
			System.out.println("Al jugador no le quedan cartas");
	}
	
	public boolean tienePares() {
		for (int i = 0; i < mano.size() - 1; i++) {
            for (int j = i + 1; j < mano.size(); j++) {
                if (mano.get(i).getValor() == mano.get(j).getValor())
                    return true;
            }
        }
        return false;
	}
	
	public boolean tieneJuego() {
		int suma = 0;
		for(Carta carta : mano)
			suma += carta.getValor();
		if (suma >= 31)
			return true;
		
		return false;
	}

	public void ordenarMano(){
        	Collections.sort(this.mano, new Comparator<Carta>() {
            		@Override
            		public int compare(Carta p1, Carta p2) {
                		return Integer.valueOf(p2.getValor()).compareTo(Integer.valueOf(p1.getValor()));
            		}
        	});
   	}
	
	public int puntuarGrande() {
		return 0;
	}
	
	public int puntuarChica() {
		return 0;
	}
	
	public int puntuarPares() {
		return 0;
	}

	public int puntuarJuego(){
		return 0;
	}
	
	public int puntuarPunto(){
		int suma = 0;
		for(Carta c : mano)
			suma += c.getValor();
		return suma;
	}
	
	public String toString() {
		StringBuilder m = new StringBuilder();
		for (Carta c : mano)
			m.append(c).append("-");
		return m.toString();
	}
}
