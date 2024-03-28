package mus.control;

import java.util.List;
import java.util.Scanner;

import mus.control.commands.Command;
import mus.control.commands.CommandGenerator;
import mus.exceptions.CommandParseException;
import mus.exceptions.OrdagoException;
import mus.exceptions.gameObjects.TirarCartaException;
import mus.logic.Game;
import mus.logic.GameControl;
import mus.logic.RondaDeJuego;
import mus.logic.gameobjects.Jugador;

public class Controller {
	private GameControl game;
	private Scanner scanner;

	public Controller() {
		scanner = new Scanner(System.in);
		game = (GameControl) new Game(this);
	}
	
	public void run() {
    	game.jugar();
	}
	
	public boolean pedirComando(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> availableCommands) throws OrdagoException {
		try{
			String[] words = prompt(String.format(msg, jugador.getNombre()));
			Command c = new CommandGenerator(availableCommands).parse(words);
			return c.execute((GameControl) game, ronda, jugador);
		} catch(CommandParseException cpe) {
			System.out.println(cpe.getMessage());
			return pedirComando(ronda, jugador, msg, availableCommands);
		} catch(TirarCartaException tce) {
			System.out.println(tce.getMessage());
			return pedirComando(ronda, jugador, msg, availableCommands);
		}
	}
	
	private String[] prompt(String msg){
		System.out.println(msg);
		String line = scanner.nextLine();
		String[] words = line.toLowerCase().trim().split("\\s+");
		return words;
	}
}