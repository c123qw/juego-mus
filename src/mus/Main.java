package mus;

import mus.logic.Game;
import mus.control.Controller;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
        Game game = new Game();
        Scanner scanner = new Scanner(System.in);
        Controller controller = new Controller(game, scanner);
        //game.jugar();
        //game.mostrarMarcador();
    }
}
