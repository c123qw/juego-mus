package mus.control;

import java.util.List;
import java.util.Scanner;

import mus.control.commands.Command;
import mus.control.commands.CommandGenerator;
import mus.exceptions.CommandExecuteException;
import mus.exceptions.CommandParseException;
import mus.logic.Game;
import mus.logic.GameUser;
import mus.logic.RondaDeJuego;
import mus.logic.gameobjects.Jugador;
import mus.view.BoardPrinter;
import mus.view.GamePrinter;

public class Controller {
	private Game game;
	private Scanner scanner;
	private GamePrinter printer;

	public Controller() throws Exception{
		scanner = new Scanner(System.in);
		game = new Game(this);
		printer = new BoardPrinter(game);
	}
	
	public void run() {
	    try{
	    	game.jugar();
	    	printEndMessage();
	    } catch(Exception e) {
	    	System.out.println(e.getMessage());
	    }
	}
	
	public boolean pedirComando(RondaDeJuego ronda, Jugador jugador, String msg, List<Command> availableCommands) throws Exception {
		try{
			String[] words = prompt(String.format(msg, jugador.getNombre()));
			Command c = new CommandGenerator(availableCommands).parse(words);
			return c.execute((GameUser) game, ronda, jugador);
		} catch(CommandParseException e) {
			System.out.println(e.getMessage());
			return pedirComando(ronda, jugador, msg, availableCommands);
		} catch(CommandExecuteException cee) {
			return pedirComando(ronda, jugador, msg, availableCommands);
		}
	}
	
	private String[] prompt(String msg){
		System.out.println(msg);
		String line = scanner.nextLine();
		String[] words = line.toLowerCase().trim().split("\\s+");
		return words;
	}
	
	/*private void printGame() {
		System.out.println(printer);
	}*/
	
	public void printEndMessage() {
		System.out.println(printer.endMessage());
	}
}
