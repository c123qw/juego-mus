package gameobjects;

public class Jugador {
	private Mano cartas;
	private Equipo equipo;
	private String nombre;
	private boolean tienePares;
    	private boolean tieneJuego;
    	private int juego;
	
	public Jugador(Equipo equipo) {
		cartas = new Mano();
		this.equipo = equipo;
		this.nombre = nombre;
		this.tienePares  =false;
        	this.tieneJuego = false;
        	this.juego = 0;
	}
	
	public void recibirCarta(Carta carta) {
		cartas.add(carta);
	}
	
	private void tirarCarta(Carta carta) {
		cartas.remove(carta);
	}

	public boolean getTienePares(){
        	return this.tienePares;
   	}
	
    	public boolean getTieneJuego(){
        	return this.tieneJuego;
    	}
	
	public void mus() {
		
	}
}
