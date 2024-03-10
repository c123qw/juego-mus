package mus.gameobjects;

public class Jugador {
	private Mano mano;
	private Equipo equipo;
	private String nombre;
    	private int juego;
	
	public Jugador(Equipo equipo, String nombre) {
		this.mano = new Mano();
		this.equipo = equipo;
		this.nombre = nombre;
	}
	
	public void setMano() {
	    this.mano = new Mano();
	}

	public Mano getMano() {
		return this.mano;
	}
	
	public int getNumCartas() {
		return mano.getNumCartas();
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void recibirCarta(Carta carta) {
		mano.add(carta);
	}
	
	private void tirarCarta(Carta carta) {
		mano.remove(carta);
	}

	public boolean tienePares(){
        	return mano.tienePares();
   	}
	
   	public boolean tieneJuego(){
       		return mano.tieneJuego();
    	}
    
    	public void setJuego(){
        	int juegoActual = 0;
        	for(int i = 0; i < 4; i++){

            		if (this.mano.getMano().get(i).getValor() >= 10){
                		juegoActual = juegoActual + 10;
            		}
            		else {
                		juegoActual = juegoActual + this.mano.getMano().get(i).getValor();
            		}
        	}

        	this.juego = juegoActual;
    	}
    
    	public int getJuego(){
        	return this.juego;
    	}
	
    	public String mostrarMano(){
        	int numCarta = 0;
        	String s = "- Mano de " + this.nombre + ": ";
        	for(int i = 0; i < this.mano.getMano().size(); i++){
            		numCarta = numCarta + 1;
            		s = s + numCarta + ":" + this.mano.getMano().get(i).mostrarCarta();
        	}
        	s = s + "";
        	return s;
    	}

	public boolean quiere_mus() {
		//leer input si o no
		if (input == "NO") {
			return false;
		}
		else if (input == "SI") {
			return true;
		}
		else {
			//lanzar excepcion
		}
	}
}
