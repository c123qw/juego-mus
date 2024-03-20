package mus.control;

import java.util.Scanner;

import mus.logic.Game;
import mus.view.BoardPrinter;
import mus.view.GamePrinter;
import mus.view.Messages;

public class Controller {
	private Game game;
	private Scanner scanner;
	private GamePrinter printer;

	public Controller(Game game, Scanner scanner) {
		this.game = game;
		this.scanner = scanner;
		printer = new BoardPrinter(game);
	}
	
	private String[] prompt() {
		System.out.print(Messages.PROMPT);
		String line = scanner.nextLine();
		String[] words = line.toLowerCase().trim().split("\\s+");

		System.out.println(Messages.debug(line));

		return words;
	}
	
	public void run() {
	    game.jugar();
	    printEndMessage();
	}
	
	private void printGame() {
		System.out.println(printer);
	}
	
	public void printEndMessage() {
		System.out.println(printer.endMessage());
	}
}
