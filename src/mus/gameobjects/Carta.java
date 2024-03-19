package mus.gameobjects;

public class Carta {
	private String palo;
	private int numero;
	private int valor;
	private int escalaValor;
	
	public Carta(String palo, int numero) {
		this.palo = palo;
		this.numero = numero;
		valor = valorOf(numero);
		escalaValor = escalaValorOf(numero);
	}
	
	public Carta(int numero) {
		this.numero = numero;
		valor = valorOf(numero);
		palo = null;
	}
	
	public int getNumero() {
		return numero;
	}
	
	public int getValor() {
		return valor;
	}
	
	public int getEscalaValor() {
		return escalaValor;
	}
	
	public static Carta toCarta(String c) {
		int numero = Character.getNumericValue(c.charAt(0));
		String palo = Carta.toPalo(c.charAt(1));
		return new Carta(palo, numero);
	}
	
	private static String toPalo(char p) {
		if(p == 'O')		return "OROS";
		else if(p == 'E')	return "ESPADAS";
		else if(p == 'C')	return "COPAS";
		
		return "BASTOS";
	}
	
	private static int valorOf(int numero) {
		if(numero == 2)	return 1;
		else if(numero == 11 || numero == 12 || numero == 3)	return 10;
		
		return numero;
	}
	
	private static int escalaValorOf(int numero) {
		if (numero == 1 || numero == 2)	return 1;
		else if(numero == 3) return 8;
		else if(numero >= 4 && numero <= 7) return numero - 2;
		
		return numero - 4;
	}
	
	public String toString() {
		return numero + palo;
	}
	
	public boolean equals(Carta c) {
		return escalaValor == c.escalaValor;
	}
}