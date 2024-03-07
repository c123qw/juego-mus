package mus.view;

import mus.logic.Juego;

public abstract class GamePrinter {
	
	protected Juego game;
	
	public GamePrinter(Juego game) {
		this.game = game;
	}

	public abstract String endMessage();
	
}
