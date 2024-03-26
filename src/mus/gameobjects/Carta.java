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
	
	public static Carta toCarta(String n, String p) {
		int numero = Integer.parseInt(n);
		String palo = Carta.toPalo(p);
		return new Carta(palo, numero);
	}
	
	private static String toPalo(String p) {
		if(p.toUpperCase().equals("O"))		return "OROS";
		else if(p.toUpperCase().equals("E"))	return "ESPADAS";
		else if(p.toUpperCase().equals("C"))	return "COPAS";
		
		return "BASTOS";
	}
	
	public static int valorOf(int numero) {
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
		return Integer.toString(numero) + String.valueOf(palo.charAt(0));
	}
	
	public boolean equals(Carta c) {
		return escalaValor == c.escalaValor;
	}
	
	public boolean equalsCarta(Carta c) {
		return numero == c.numero && palo.equalsIgnoreCase(c.palo);
	}
}