package mus.gameobjects;

public class Carta {
	private String palo;
	private int numero;
	private int valor;
	
	public Carta(String palo, int numero) {
		this.palo = palo;
		this.numero = numero;
		this.valor = valorOf(numero);
	}
	
	public String getPalo() {
		return palo;
	}
	
	public int getNumero() {
		return numero;
	}
	
	public int getValor() {
		return valor;
	}

	public String mostrarCarta(){
        	return "[" + numero + "," + palo + "] ";
    }
	
	public static Carta toCarta(String c) {
		int numero = (int) c.charAt(0);
		String palo = Carta.toPalo(c.charAt(1));
		return new Carta(palo, numero);
	}
	
	private static String toPalo(char p) {
		if(p == 'O')
			return "OROS";
		else if(p == 'E')
			return "ESPADAS";
		else if(p == 'C')
			return "COPAS";
		return "BASTOS";
	}
	
	private static int valorOf(int numero) {
		if(numero == 2)
			return 1;
		else if(numero == 11 || numero == 12 || numero == 3)
			return 10;
		
		return numero;
	}
	
	public String toString() {
		return numero + palo;
	}
}