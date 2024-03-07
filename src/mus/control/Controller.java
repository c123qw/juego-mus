package mus.control;

import mus.view.Messages;
import mus.logic.Juego;
import mus.view.BoardPrinter;
import mus.view.GamePrinter;

import java.util.Scanner;

import mus.command.Commands;
import mus.command.CommandGenerator;
import mus.exceptions.CommandExecuteException;
import mus.exceptions.CommandParseException;

public class Controller {
	
	private Juego game;
	private Scanner scanner;
	private GamePrinter printer;

	public Controller(Juego game, Scanner scanner) {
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
	    

	    printEndMessage();
	}
	
	private void printGame() {
		System.out.println(printer);
	}
	
	public void printEndMessage() {
		System.out.println(printer.endMessage());
	}
}
