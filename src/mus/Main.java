package mus;

import mus.logic.Game;

public class Main {
	public static void main(String[] args) {
		try {
	        Game game = new Game();
	        game.jugar();
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
    }
}