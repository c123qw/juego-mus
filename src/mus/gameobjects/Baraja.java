package mus.gameobjects;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Baraja {
	private List<Carta> baraja;
	private List<Carta> monton;
	
	public Baraja() {
		List<String> palos = Arrays.asList("OROS", "COPAS", "ESPADAS", "BASTOS");
		for (String palo : palos) {
			for(int j = 0; j < 12; j++) {
				if(j != 8 && j != 9) {
					Carta carta = new Carta(palo, j + 1);
					baraja.add(carta);
				}
			}
		}
	}
	
	public List<Carta> getBaraja(){
		return baraja;
	}
	
	private boolean hayCartas() {
		return baraja.size() > 0;
	}

	public int cartasRestantes(){
        	return baraja.size();
    }
	
	public Carta primeraCarta() {
	    return baraja.get(0);
	}
	
	public void barajar() {
		Collections.shuffle(baraja);
	}
	
	public void eliminarCarta() {
		anyadirMonton(baraja.get(0));
	    baraja.remove(0);
	}
	
	public void anyadirMonton(Carta carta) {
		monton.add(carta);
	}
	
	public Carta repartirCarta() {
		if (hayCartas()) {
		    Carta carta = primeraCarta();
		    eliminarCarta();
		    return carta;
		}
		else {
			baraja = monton;
			monton = new ArrayList<Carta>();
			barajar();
			return repartirCarta();
		}
	}
}