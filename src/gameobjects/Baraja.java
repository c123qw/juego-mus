package gameobjects;
import java.util.List;
import java.util.Arrays;
import java.util.Collections;

public class Baraja {
	private List<Carta> baraja;
	private int numero_cartas = 40;
	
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
	
	public void barajar() {
		Collections.shuffle(baraja);
	}

	public int cartasRestantes(){
        	return this.baraja.size();
    	}

	public List<Carta> getBaraja(){
		return this.baraja;
	}
	public Carta primeraCarta() {
	    return this.baraja.get(0);
	}
	
	public void eliminarCarta() {
	    this.baraja.remove(0);
	}
	
	public Carta repartirCarta() {
	    Carta carta = primeraCarta();
	    eliminarCarta();
	    return carta;
	}

}
