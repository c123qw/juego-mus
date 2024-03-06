package gameobjects;

public class Carta {
	private String palo;
	private int valor;
	
	public Carta(String palo, int valor) {
		this.palo = palo;
		this.valor = valor;
	}
	
	public String getPalo() {
		return this.palo;
	}
	
	public int getValor() {
		return this.valor;
	}

	public String mostrarCarta(){
        	String s="["+this.numero+","+this.palo+"] ";
        	return s;
    	}
}
