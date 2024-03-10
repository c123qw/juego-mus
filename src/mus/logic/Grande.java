package mus.logic;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

import mus.gameobjects.Jugador;

public class Grande extends Ronda {
	private boolean hayEnvite;
	Grande(Game game){
		super(game);
		hayEnvite = false;
	}
	
	public void jugar() {
		for (int i = 0; i < Game.NUM_JUGADORES; i++) {
			Jugador jugador = game.getJugadorAt((i + game.getMano()) % Game.NUM_JUGADORES);
			if(envidar(jugador)) {
				apuestaActual += envite(jugador);
				jugadorApuesta = jugador;
				hayEnvite = true;
				break;
			}
		}
		if (hayEnvite) {
			boolean igualadas = false;
			while(!igualadas) {
				for (int i = 0; i < Game.NUM_JUGADORES; i++) {
					Jugador jugador = game.getJugadorAt((i + game.getMano()) % Game.NUM_JUGADORES);
					if(jugador.getEquipo().getNombre() != jugadorApuesta.getEquipo().getNombre()) {
						String accion = respuestaEnvite(jugador);
						if (accion == "VEO") {
							igualadas = true;
							break;
						}
						
						else if (accion == "SUBO") {
							int num = subirEnvite(jugador);
							apuestaActual += num;
							jugadorApuesta = jugador;
						}
					}
				}
			}
		}		
	}
	
	private boolean envidar(Jugador jugador) {
		try {
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			System.out.println(jugador.getNombre() + "que quieres hacer?(PASO-ENVIDO");
			if(reader.readLine() == "ENVIDO")
				return true;
			
			return false;
			
		} catch(IOException e) {
			System.out.println("Error al leer la entrada. Se vuelve a intentar");
			return envidar(jugador);
		}
	}
	
	private int envite(Jugador jugador) {
		try {
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			System.out.println(jugador.getNombre() + "cuantas quieres envidar?(int() - Ordago:-1");
			return Integer.parseInt(reader.readLine());
		} catch(IOException e) {
			System.out.println("Error al leer la entrada. Se vuelve a intentar");
			return envite(jugador);
		}
	}
	
	private String respuestaEnvite(Jugador jugador) {
		try {
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			System.out.println(jugador.getNombre() + "Ves, subes o pasas?");
			return reader.readLine();
				
		} catch(IOException e) {
			System.out.println("Error al leer la entrada. Se vuelve a intentar");
			return respuestaEnvite(jugador);
		}
	}
	
	private int subirEnvite(Jugador jugador) {
		try {
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
			System.out.println(jugador.getNombre() + "cuantas quieres subir?(int() - Ordago:-1");
			return Integer.parseInt(reader.readLine());
		} catch(IOException e) {
			System.out.println("Error al leer la entrada. Se vuelve a intentar");
			return envite(jugador);
		}
	}
}


