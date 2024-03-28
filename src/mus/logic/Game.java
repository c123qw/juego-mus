package mus.logic;

import java.util.ArrayList;
import java.util.List;

import mus.control.Controller;
import mus.control.commands.Command;
import mus.exceptions.OrdagoException;
import mus.exceptions.RepartirCartaException;
import mus.exceptions.gameObjects.JugadorException;
import mus.logic.gameobjects.*;
import mus.view.Messages;

public class Game implements GameRondas, GameUser{
	public static final int PUNTUACION_VICTORIA = 40;
	public static final int NUM_JUGADORES = 4;
	
	private Controller controller;
    private Equipo equipo1;
    private Equipo equipo2;
    private Baraja baraja;
    ArrayList <Jugador> jugadores = new ArrayList<>();
    private int pos_mano;
    private Ronda[] rondas;
    
    
    //CONSTRUCTORES
    public Game(Controller controller) {
    	this.controller = controller;
        equipo1 = new Equipo("equipo 1 (J-L)");
        equipo2 = new Equipo("equipo 2 (N-S)");
        jugadores = initJugadores(equipo1, equipo2);   
        baraja = new Baraja();
        pos_mano = 0;
    }
    
    
    //MÉTODOS DE LA INTERFAZ GameControl
	public void jugar() {
        while (!hayGanador()) {
        	repartir();
        	rondas = initRondas();
        	System.out.println("///////////////////////////////////////////");
            System.out.println(this);
            
            for (Ronda ronda : rondas) {
            	try {
                	ronda.jugar();
                	System.out.println(this);
                    if (hayGanador())
                        break;
            	} catch(OrdagoException e) {
            		ronda.sumarPuntos();
            		break;
            	}
            }
            if(!hayGanador())
            	sumarPuntos();
        }
    }
    
	public boolean mus() {
		return true;
	}
	
	public boolean cortar() {
		return false;
	}
	
	public boolean darseMus(Jugador jugador, int numCartas, ArrayList<Carta> cartas) throws JugadorException{
		if(numCartas == 4)		tirarseTodas(jugador);
		Mano aux = new Mano(jugador.getMano());
		try {
			for (Carta c : cartas)
				tirarCarta(c, jugador);
		} catch(JugadorException tce) {
			setMano(jugador, aux);
			throw tce;
		}
		return true;
	}
	
	public boolean pasar() {
		return false;
	}
	
	public boolean envidar(RondaDeJuego ronda, Jugador jugador, int envite) {
		return ronda.envidar(jugador, envite);
	}
	
	public boolean subir(RondaDeJuego ronda, Jugador jugador, int subida) {
		return ronda.subir(jugador, subida);
	}
	
	public boolean ver(RondaDeJuego ronda, Jugador jugador) throws OrdagoException{
		return ronda.ver(jugador);
	}
	
	public boolean ordago(RondaDeJuego ronda, Jugador jugador) throws OrdagoException{
		return ronda.ordago(jugador);
	}
	
	
	
    // 	MÉTODOS DE LA INTERFAZ GameRondas
    public boolean sonPareja(Jugador j1, Jugador j2) {
		return j1.esParejaDe(j2);
	}
    
    public int getMano() {
    	return pos_mano;
    }
    
    public Jugador getJugadorAt(int pos){
    	return jugadores.get((pos + pos_mano) % NUM_JUGADORES);
    }
    
    public int getNumCartas(Jugador jugador) {
    	return jugador.getNumCartas();
    }
    
    public boolean tienePares(Jugador jugador) {
		return jugador.tienePares();
	}
	
	public boolean tieneJuego(Jugador jugador) {
		return jugador.tieneJuego();
	}
	
	public void addPuntos(Equipo equipo, int puntos) {
		equipo.addPuntos(puntos);
	}

	public void repartirCarta(Jugador jugador) throws RepartirCartaException {
    	try{
    		jugador.recibirCarta(baraja.repartirCarta());
    	}catch(JugadorException je) {
    		throw new RepartirCartaException(String.format(Messages.ERROR_REPARTIR_CARTA, jugador), je);
    	}
    }
	
	public boolean pedirComando(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles) throws OrdagoException{
    	return controller.pedirComando(ronda, jugador, msg, comandosPosibles);
    }
    
    
    
	//  MÉTODOS DE LA INTERFAZ GameUser   	
    public void anyadirMonton(Carta carta) {
    	baraja.anyadirMonton(carta);
    }
    
	
	
    //  MÉTODOS INICIALIZADORES AUXILIARES
    private void initBaraja() {
    	baraja = new Baraja();
    }
    
    private Ronda[] initRondas() {
    	return new Ronda[] {
        		new Mus((GameRondas)	this),
        		new Grande((GameRondas)	this),
        		new Chica((GameRondas)	this),
        		new Pares((GameRondas)	this),
        		new Juego((GameRondas)	this)};
    }
    
    private ArrayList <Jugador> initJugadores(Equipo e1, Equipo e2){
    	ArrayList<Jugador> jugadores = new ArrayList<Jugador>();
    	jugadores.add(new Jugador(this, e1, "Juguetito"));
        jugadores.add(new Jugador(this, e2, "NotaLoca"));
        jugadores.add(new Jugador(this, e1, "LINDO"));
        jugadores.add(new Jugador(this, e2, "Serebro"));
        return jugadores;
    }
    
    
    
	//  MÉTODOS AUXILIARES
	private boolean hayGanador(){
        return equipo1.getPuntuacion() > PUNTUACION_VICTORIA || equipo2.getPuntuacion() > PUNTUACION_VICTORIA;
    }
		
	private void cambiarMano() {
		pos_mano = (pos_mano + 1) % NUM_JUGADORES;
	}
    
    private void repartir(){
    	tirarseCartas();
    	cambiarMano();
    	initBaraja();
    	baraja.barajar();
    	try {
    		for (int i = 0; i < Mano.MAX_CARTAS_MANO; i++) {
        		for (int j = 0; j < Game.NUM_JUGADORES; j++)
        			repartirCarta(getJugadorAt(j));
        	}
    	}catch(RepartirCartaException rce) {
    		System.out.println(rce);
    	}
    }
    
    private void tirarseCartas(){
		for (int j = 0; j < Game.NUM_JUGADORES; j++)
			tirarseTodas(getJugadorAt(j));
    }
    
    private void tirarseTodas(Jugador jugador) {
    	jugador.tirarseTodas();
    }
	
    private void tirarCarta(Carta carta, Jugador jugador) throws JugadorException{
    	try{
    		jugador.tirarCarta(carta);
    		anyadirMonton(carta);
    	}catch(JugadorException je) {
    		//throw new RepartirCartaException(String.format(Messages.ERROR_REPARTIR_CARTA, jugador), je);
    		throw je;
    	}
    }
    
	private void setMano(Jugador jugador, Mano mano) {
		jugador.setMano(mano);
	}
    
	private void sumarPuntos() {
		for (Ronda ronda : rondas) {			
        	ronda.sumarPuntos();
        	mostrarMarcador();
        	if (hayGanador())
        		break;
		}
	}
	
	private void mostrarMarcador() {
		System.out.println(equipo1);
		System.out.println(equipo2);		
	}
	
	public String toString() {
		StringBuilder game = new StringBuilder();
		game.append(equipo1).append("\n");
		game.append(equipo2).append("\n");
		game.append("                  ºº").append(getJugadorAt(0));
		game.append("                  \n\n\n").append(getJugadorAt(1));
		game.append("                  ").append(getJugadorAt(3)).append("\n\n\n");
		game.append("                  ").append(getJugadorAt(2)).append("\n\n\n");
				
		return game.toString();
	}
}