package mus.command;

import java.util.List;
import java.util.ArrayList;
import mus.gameobjects.Carta;
import mus.gameobjects.Jugador;
import mus.logic.Game;
import mus.logic.RondaDeJuego;

public class TirarCartasCommand extends Command{
	private int numCartas;
	private List<Carta> cartas;
	
	@Override
	protected String getName() {
		return "Tirar";
	}

	@Override
	public String getShortcut() {		
		return "T";
	}

	@Override
	public Command parse(String[] commandWords) {
		try {
			cartas = new ArrayList<>();
		    if(matchCommandName(commandWords[0])){
		    	numCartas = Integer.parseInt(commandWords[1]);
		    	if(numCartas != 4) {
			    	for(int i = 0; i < numCartas*2; i+=2)
			    		cartas.add(Carta.toCarta(commandWords[2+i], commandWords[3+i]));
		    		
		    	}
		    	return this;
		    }
		    return null;
		} catch (NumberFormatException e) {
		    return null;
		}
	}

	@Override
	public boolean execute(Game game, RondaDeJuego ronda, Jugador jugador){
		if(numCartas == 4)		game.tirarseCartas(jugador);
		else {
			for (Carta c : cartas)
				game.tirarCarta(c, jugador);
		}
		return true;
	}

}
