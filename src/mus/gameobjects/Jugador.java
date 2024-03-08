package mus.gameobjects;

public class Jugador {
	private Mano cartas;
	private Equipo equipo;
	private String nombre;
    private int juego;
	
	public Jugador(Equipo equipo, String nombre) {
		cartas = new Mano();
		this.equipo = equipo;
		this.nombre = nombre;
	}
	
	public void recibirCarta(Carta carta) {
		cartas.add(carta);
	}
	
	private void tirarCarta(Carta carta) {
		cartas.remove(carta);
	}

	public boolean tienePares(){
        	return cartas.tienePares();
   	}
	
    public boolean tieneJuego(){
       	return cartas.tieneJuego();
    }
	
	public void mus() {
		
	}
}