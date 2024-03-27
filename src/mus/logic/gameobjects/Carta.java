package mus.logic.gameobjects;

import mus.view.Messages;

public class Carta {
	private enum Palo {OROS, COPAS, ESPADAS, BASTOS};
	
	private Palo palo;		//Palo de la carta
	private int numero;			//Número de la carta
	private int valor;			//Valor de la carta. Es igual al número menos en los siguientes casos: (num 2 = 3);(num 3 = 10);(figuras=10)
	private int escalaValor;	//(1 y 2 -> 1); (4 -> 2); (5 -> 3); (6 -> 4); (7 -> 5); (10 -> 6); (11 -> 7); (12 y 3 -> 8) 
	
	
	
	//	CONSTRUCTORES
	private Carta(Palo palo, int numero) throws Exception {
		this.palo = palo;
		this.numero = numero;
		valor = valorDe(numero);
		escalaValor = escalaValorDe(numero);
	}
	
	public Carta(String palo, int numero) throws Exception{
		this(Carta.toPalo(palo), numero);
	}
	
	public Carta(String palo, String numero) throws Exception{
		this(Carta.toPalo(palo), Integer.parseInt(numero));
	}
	
	
	
	//	MÉTODOS PÚBLICOS
	public int getNumero() {
		return numero;
	}
	
	public int getValor() {
		return valor;
	}
	
	public int getEscalaValor() {
		return escalaValor;
	}
	
	public String toString() {
		return Integer.toString(numero) + String.valueOf(palo.name().charAt(0));
	}
	
	public boolean equals(Carta c) {
		return numero == c.numero && palo.equals(c.palo);
	}
	
	public boolean equalsEscalaValor(Carta c) {
		return escalaValor == c.escalaValor;
	}
	
	
	
	//  MÉTODOS AUXILIARES PRIVADOS Y ESTÁTICOS
	private static Palo toPalo(String palo) throws Exception{
		if(palo.toUpperCase().equals("O") || palo.toUpperCase().equals("OROS"))		return Palo.OROS;
		if(palo.toUpperCase().equals("C") || palo.toUpperCase().equals("COPAS"))		return Palo.COPAS;
		if(palo.toUpperCase().equals("E") || palo.toUpperCase().equals("ESPADAS"))	return Palo.ESPADAS;
		if(palo.toUpperCase().equals("B") || palo.toUpperCase().equals("BASTOS"))		return Palo.BASTOS;
		
		throw new Exception(String.format(Messages.PALO_INEXISTENTE, palo));
	}
	
	private static int valorDe(int numero) throws Exception {
		if(numero == 2)	return 1;
		else if(numero == 11 || numero == 12 || numero == 3)	return 10;
		else if(numero == 8 || numero == 9 || numero < 1 || numero > 12) throw new Exception(String.format(Messages.NUMERO_INEXISTENTE, numero));
		return numero;
	}
	
	private static int escalaValorDe(int numero) {
		if (numero == 1 || numero == 2)	return 1;
		else if(numero == 3) return 8;
		else if(numero >= 4 && numero <= 7) return numero - 2;
		
		return numero - 4;
	}
}