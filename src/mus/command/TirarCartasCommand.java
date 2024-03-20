package mus.command;

import java.util.List;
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
		    if(matchCommandName(commandWords[0])){
		    	numCartas = Integer.parseInt(commandWords[1]);
		    	for(int i = 0; i < numCartas; i++)
		    		cartas.add(Carta.toCarta(commandWords[2+i]));
		    	return this;
		    }
		    return null;
		} catch (NumberFormatException e) {
		    return null;
		}
	}

	@Override
	public boolean execute(RondaDeJuego ronda, Jugador jugador) {
		for (Carta c : cartas) {
			game.tirarCarta(c, jugador);
			game.anyadirMonton(c);
		}
		return true;
	}

}
