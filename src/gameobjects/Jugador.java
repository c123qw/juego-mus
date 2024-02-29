package gameobjects;

public class Jugador {
	private Mano cartas;
	private Equipo equipo;
	
	public Jugador(Equipo equipo) {
		cartas = new Mano();
		this.equipo = equipo;
	}
	
	public void recibirCarta(Carta carta) {
		cartas.add(carta);
	}
	
	private void tirarCarta(Carta carta) {
		cartas.remove(carta);
	}
	
	public void mus() {
		
	}
}
