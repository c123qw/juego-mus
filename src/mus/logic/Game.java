package mus.logic;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import mus.command.Command;
import mus.command.CommandGenerator;
import mus.exceptions.CommandParseException;
import mus.exceptions.OrdagoException;
import mus.gameobjects.*;

public class Game {
	public static final int PUNTUACION_VICTORIA = 40;
	public static final int NUM_JUGADORES = 4;
	
	private Scanner scanner;
    private Equipo equipo1;
    private Equipo equipo2;
    private Baraja baraja;
    ArrayList <Jugador> jugadores = new ArrayList<>();
    private int pos_mano;
    private Ronda[] rondas;
    //private List<Mano> manosPosibles;

    public Game() {
    	scanner = new Scanner(System.in);
        equipo1 = new Equipo("equipo 1 (J-L)");
        equipo2 = new Equipo("equipo 2 (N-S)");
        jugadores.add(new Jugador(this, equipo1, "Juguetito"));
        jugadores.add(new Jugador(this, equipo2, "NotaLoca"));
        jugadores.add(new Jugador(this, equipo1, "LINDO"));
        jugadores.add(new Jugador(this, equipo2, "Serebro"));   
        baraja = new Baraja();
        pos_mano = 0;
        jugar();
        //manosPosibles = manosPosibles();
    }
    
    private void initBaraja() {
    	baraja = new Baraja();
    }
    
    //Métodos observadores
    public int getMano() {
    	return pos_mano;
    }
    
    public Baraja getBaraja() {
    	return baraja;
    }
    
    public ArrayList <Jugador> getJugadores(){
    	return jugadores;
    }
    
    public Jugador getJugadorAt(int pos){
    	return jugadores.get((pos + pos_mano) % NUM_JUGADORES);
    }
	
	public boolean tienePares(Jugador jugador) {
		return jugador.tienePares();
	}
	
	public boolean tieneJuego(Jugador jugador) {
		return jugador.tieneJuego();
	}
	
	public boolean sonPareja(Jugador j1, Jugador j2) {
		return j1.esParejaDe(j2);
	}
	
	public boolean hayGanador(){
        return equipo1.getPuntuacion() > PUNTUACION_VICTORIA || equipo2.getPuntuacion() > PUNTUACION_VICTORIA;
    }
	
	public void mostrarMarcador() {
		System.out.println(equipo1);
		System.out.println(equipo2);		
	}
	
	//Métodos mutadores
	public void addPuntos(Equipo equipo, int puntos) {
		equipo.addPuntos(puntos);
	}
	
	private void cambiarMano() {
		pos_mano = (pos_mano + 1) % NUM_JUGADORES;
	}
    
    
    //Métodos para repartir
    public void repartir() {
    	baraja.barajar();
    	for (int i = 0; i < Mano.MAX_CARTAS_MANO; i++) {
    		for (int j = 0; j < Game.NUM_JUGADORES; j++) {
    			Jugador jugador = getJugadorAt(j);
    			repartirCarta(jugador);
    		}
    	}
    }
    
    public void tirarseCartas() {
		for (int j = 0; j < Game.NUM_JUGADORES; j++)
			tirarseCartas(getJugadorAt(j));
    }
    
    public void repartirCarta(Jugador jugador) {
    	Carta carta = baraja.repartirCarta();
    	jugador.recibirCarta(carta);
    }
    
    //Métodos para la fase de Mus
	public boolean quiereMus(Jugador jugador) throws OrdagoException{
		return jugador.quiereMus();
	}
	
	public void darseMus(Jugador jugador) throws OrdagoException {
		jugador.darseMus();
	}
	

    public int getNumCartas(Jugador jugador) {
    	return jugador.getNumCartas();
    }
    
    public void tirarseCartas(Jugador jugador) {
    	jugador.tirarseCartas();
    }
	
    public void tirarCarta(Carta carta, Jugador jugador) {
    	jugador.tirarCarta(carta);
    	baraja.anyadirMonton(carta);
    }
	
	public void sumarPuntos() {
		for (Ronda ronda : rondas) {			
        	ronda.sumarPuntos();
        	mostrarMarcador();
        	if (hayGanador())
        		break;
		}
	}
	
	public void jugar() {
        while (!hayGanador()) {
        	System.out.println("///////////////////////////////////////////");
        	cambiarMano();
        	initBaraja();
            repartir();
            System.out.println(this);
            
            rondas = new Ronda[] {new Mus(this), new Grande(this), new Chica(this), new Pares(this), new Juego(this)};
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
            	tirarseCartas();
            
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
	
	public Command prompt(String msg, List<Command> availableCommands) {
		try {
			System.out.println(msg);
			String line = scanner.nextLine();
			String[] words = line.toLowerCase().trim().split("\\s+");
			
			CommandGenerator cg = new CommandGenerator(availableCommands);
			return cg.parse(words);
		} catch(CommandParseException e) {
			System.out.println("No se ha podido parsear el comando. Introduce un comando válido");
			return prompt(msg, availableCommands);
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
	
	/*private List<Mano> manosPosibles(){
		List<Integer> b = initBar();
		List<Mano> allManos = new ArrayList<Mano>();
		int[] indices = new int[Mano.MAX_CARTAS_MANO];
		Arrays.fill(indices, 0);
		
		int m = b.size();
		int n = Mano.MAX_CARTAS_MANO;
		
		while(true) {
			boolean salio = false;
			int saleEn = n - 1;
			for(int i = n - 1; i >= 0; i--) {
				saleEn = i;
				if(indices[i] != m - 1) {
					salio = true; 
					break;
				}
			}
			allManos.add(new Mano(indices, b));
			if(!salio)  return allManos;
			for(int i = saleEn; i < Mano.MAX_CARTAS_MANO; i++)
				indices[i] = indices[i] + 1;
		}
	}
	
	private List<Integer> initBar(){
		List<Integer> b = new ArrayList<>();
		for(int i = 1; i <= 12; i++) {
			if(i != 2 && i != 3 && i != 8 && i != 9)
				b.add(i);
		}
		return b;
	}
	*/
}
