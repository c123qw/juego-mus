package mus.logic;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import mus.control.commands.Command;
import mus.control.commands.CommandGenerator;
import mus.exceptions.CommandExecuteException;
import mus.exceptions.CommandParseException;
import mus.exceptions.OrdagoException;
import mus.logic.gameobjects.*;

public class Game implements GameRondas, GameUser{
	public static final int PUNTUACION_VICTORIA = 40;
	public static final int NUM_JUGADORES = 4;
	
	private Scanner scanner;
    private Equipo equipo1;
    private Equipo equipo2;
    private Baraja baraja;
    ArrayList <Jugador> jugadores = new ArrayList<>();
    private int pos_mano;
    private Ronda[] rondas;

    public Game() throws Exception{
    	scanner = new Scanner(System.in);
        equipo1 = new Equipo("equipo 1 (J-L)");
        equipo2 = new Equipo("equipo 2 (N-S)");
        jugadores = initJugadores(equipo1, equipo2);   
        baraja = new Baraja();
        pos_mano = 0;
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
	
	public void darseMus(Jugador jugador) throws Exception, CommandExecuteException, OrdagoException {
		jugador.darseMus();
	}
	
	public void repartirCarta(Jugador jugador) throws Exception {
    	Carta carta = baraja.repartirCarta();
    	jugador.recibirCarta(carta);
    }
	
	public boolean pedirComando(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> comandosPosibles) throws Exception, CommandExecuteException, OrdagoException{
    	return jugador.pedirComando(ronda, msg, comandosPosibles);
    }
    
    
    
	//  MÉTODOS DE LA INTERFAZ GameUser
	public Command prompt(String msg, List<Command> availableCommands) throws Exception {
		try {
			System.out.println(msg);
			String line = scanner.nextLine();
			String[] words = line.toLowerCase().trim().split("\\s+");
			
			CommandGenerator cg = new CommandGenerator(availableCommands);
			return cg.parse(words);
		} catch(CommandParseException e) {
			System.out.println(e.getMessage());
			return prompt(msg, availableCommands);
		}
	}
    
	public void tirarseTodas(Jugador jugador) throws CommandExecuteException {
    	jugador.tirarseTodas();
    }
	
    public void tirarCarta(Carta carta, Jugador jugador) throws Exception, CommandExecuteException{
    	jugador.tirarCarta(carta);
    	anyadirMonton(carta);
    }
	
    public void anyadirMonton(Carta carta) {
    	baraja.anyadirMonton(carta);
    }
    
    
    //  MÉTODOS INICIALIZADORES AUXILIARES
    private void initBaraja() throws Exception{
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
    
    
    
    //Métodos observadores
    
    public Baraja getBaraja() {
    	return baraja;
    }
    
    public ArrayList <Jugador> getJugadores(){
    	return jugadores;
    }
	
	public boolean hayGanador(){
        return equipo1.getPuntuacion() > PUNTUACION_VICTORIA || equipo2.getPuntuacion() > PUNTUACION_VICTORIA;
    }
	
	public void mostrarMarcador() {
		System.out.println(equipo1);
		System.out.println(equipo2);		
	}
	
	//Métodos mutadores	
	private void cambiarMano() {
		pos_mano = (pos_mano + 1) % NUM_JUGADORES;
	}
    
    
    //Métodos para repartir
    public void repartir() throws Exception{
    	cambiarMano();
    	initBaraja();
    	baraja.barajar();
    	for (int i = 0; i < Mano.MAX_CARTAS_MANO; i++) {
    		for (int j = 0; j < Game.NUM_JUGADORES; j++) {
    			Jugador jugador = getJugadorAt(j);
    			repartirCarta(jugador);
    		}
    	}
    }
    
    public void tirarseCartas() throws CommandExecuteException{
		for (int j = 0; j < Game.NUM_JUGADORES; j++)
			tirarseTodas(getJugadorAt(j));
    }
    
	public void sumarPuntos() throws Exception{
		for (Ronda ronda : rondas) {			
        	ronda.sumarPuntos();
        	mostrarMarcador();
        	if (hayGanador())
        		break;
		}
	}
	
	public void jugar() throws Exception{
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
            	}catch(CommandExecuteException e) {
            		
            	}
            }
            if(!hayGanador())
            	sumarPuntos();
            try {
            	tirarseCartas();
            } catch(CommandExecuteException e) {}
            
        }
    }
	
	public void mostrarManos() {
		for(int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = getJugadorAt(i);
			if(i == 0)
				System.out.println(String.format("Mano: %s", jugador));
			else
				System.out.println(jugador);
		}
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
