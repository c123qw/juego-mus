package mus.logic;

import java.util.ArrayList;
import java.util.List;

import mus.control.Controller;
import mus.control.commands.Command;
import mus.exceptions.DarseMusException;
import mus.exceptions.OrdagoException;
import mus.exceptions.RepartirCartaException;
import mus.exceptions.gameObjectsExceptions.JugadorException;
import mus.logic.gameobjects.*;
import mus.view.Messages;

public class Game implements GameControl, GameRondas, GameUser{
	public static final int PUNTUACION_VICTORIA = 40;
	public static final int NUM_JUGADORES = 4;
	
	private Controller controller;
    private Equipo equipo1;
    private Equipo equipo2;
    private Baraja baraja;
    ArrayList <Jugador> jugadores = new ArrayList<>();
    public int pos_mano;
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
	
	public boolean darseMus(Jugador jugador, int numCartas, ArrayList<Carta> cartas) throws DarseMusException{
		try{
			return jugador.darseMus(numCartas, cartas);
		}catch(JugadorException je) {
			throw new DarseMusException(String.format(Messages.ERROR_DARSE_MUS, jugador), je);
		}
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
    
    public Jugador getJugador(int pos) {
    	if (pos == 0) {
            pos = 2;  // Si pos es 1, c�mbialo a 3
        } else if (pos == 2) {
            pos = 0;  // Si pos es 3, c�mbialo a 1
        }
    	return jugadores.get(pos);
    }
    
    public int getNumCartas(Jugador jugador) {
    	return jugador.getNumCartas();
    }
    
    public Controller getController() {
    	return controller;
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
	
	public boolean quiereMus(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles){
		return jugador.quiereMus(ronda, msg, comandosPosibles);
	}
	
	public void tirarCartas(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles){
		jugador.tirarCartas(ronda, msg, comandosPosibles);
	}
	
	public boolean enviteInicial(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles) throws OrdagoException{
		return jugador.enviteInicial(ronda, msg, comandosPosibles);
	}
	
	public boolean respuestaEnvite(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles) throws OrdagoException{
		return jugador.respuestaEnvite(ronda, msg, comandosPosibles);
	}
	
	public boolean pedirComando(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles) throws OrdagoException{
    	return controller.pedirComando(ronda, jugador, msg, comandosPosibles);
    }
	
	public void setNombreJugadores(String eq1jug1, String eq1jug2, String eq2jug1, String eq2jug2) {
		getJugadorAt(1).setNombre(eq1jug1);
		getJugadorAt(2).setNombre(eq2jug1);
		getJugadorAt(3).setNombre(eq1jug2);
		getJugadorAt(0).setNombre(eq2jug2);
	}
	
	public int getPuntuacionEquipo1() {
		return equipo1.getPuntuacion();
	}
	
	public int getPuntuacionEquipo2() {
		return equipo2.getPuntuacion();
	}
    
    
    
	//  MÉTODOS DE LA INTERFAZ GameUser   	
    public void anyadirMonton(Carta carta) {
    	baraja.anyadirMonton(carta);
    }
    
    
    //	OTROS MÉTODOS PÚBLICOS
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
	
	
    //  MÉTODOS INICIALIZADORES AUXILIARES
    private void initBaraja() {
    	baraja = new Baraja();
    }
    
    public Ronda[] initRondas() {
    	return new Ronda[] {
        		new Mus((GameRondas)	this),
        		new Grande((GameRondas)	this),
        		new Chica((GameRondas)	this),
        		new Pares((GameRondas)	this),
        		new Juego((GameRondas)	this)};
    }
    
    private ArrayList <Jugador> initJugadores(Equipo e1, Equipo e2){
    	ArrayList<Jugador> jugadores = new ArrayList<Jugador>();
    	jugadores.add(new Jugador(this, e1, "eq1jug1"));
        jugadores.add(new Jugador(this, e2, "eq2jug1"));
        jugadores.add(new Jugador(this, e1, "eq1jug2"));
        jugadores.add(new Jugador(this, e2, "eq2jug2"));
        return jugadores;
    }
    
    
	//  MÉTODOS AUXILIARES
	public boolean hayGanador(){
        return equipo1.getPuntuacion() > PUNTUACION_VICTORIA || equipo2.getPuntuacion() > PUNTUACION_VICTORIA;
    }
		
	private void cambiarMano() {
		pos_mano = (pos_mano + 1) % NUM_JUGADORES;
	}
    
    public void repartir(){
    	tirarseCartas();
    	cambiarMano();
    	initBaraja();
    	baraja.barajar();
    	try {
    		for (int i = 0; i < Mano.MAX_CARTAS_MANO; i++) {
        		for (int j = 0; j < Game.NUM_JUGADORES; j++)
        			repartirCarta(getJugador(j));
        	}
    	}catch(RepartirCartaException rce) {System.out.println(rce);}	//Esto no debería pasar nunca
    }
    
    private void tirarseCartas(){
		for (int j = 0; j < Game.NUM_JUGADORES; j++)
			tirarseTodas(getJugadorAt(j));
    }
    
    private void tirarseTodas(Jugador jugador) {
    	jugador.tirarseTodas();
    }
    
	public void sumarPuntos() {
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
}