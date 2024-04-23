package mus.logic.gameobjects;

import java.util.List;
import java.util.Random;

import mus.control.commands.Command;
import mus.exceptions.DarseMusException;
import mus.exceptions.OrdagoException;
import mus.logic.GameUser;
import mus.logic.RondaDeJuego;

public class Bot extends Jugador {
	
	//public static final List<Command> commandsEnviteInicial = Arrays.asList(new PasarCommand(), new EnvidarCommand(), new OrdagoCommand());
	//public static final List<Command> commandsRespuestaEnvite = Arrays.asList(new PasarCommand(), new VerCommand(), new SubirCommand(), new OrdagoCommand());
	//public static final List<Command> commandsRespuestaEnviteOrdago = Arrays.asList(new PasarCommand(), new VerCommand(), new OrdagoCommand());
	
	private int farolero;
	private int negrero;
	public Bot(GameUser game, Equipo equipo, String nombre, int farolero, int negrero) {
		super(game, equipo, nombre);
		this.farolero = farolero;
		this.negrero = negrero;
	}
	
	@Override
	public boolean quiereMus(RondaDeJuego ronda, String msg, List<Command> comandosPosibles){
		System.out.println(msg);
		double prob = new Random(System.currentTimeMillis()).nextDouble();
		if(prob < 0.5)	return game.cortar();
		else	return game.mus();
	}
	
	@Override
	public void tirarCartas(RondaDeJuego ronda, String msg, List<Command> comandosPosibles){
		System.out.println(msg);
		try{
			game.darseMus(this, 4, null);
		}catch(DarseMusException dme) {
			System.out.println("Exception del bot al darse Mus. Esto no puede pasar");
		}
	}
	
	@Override
	public boolean enviteInicial(RondaDeJuego ronda, String msg, List<Command> comandosPosibles) throws OrdagoException{
		System.out.println(msg);
		if (ronda.getNombre().equals("GRANDE"))
			return true;
		else if (ronda.getNombre().equals("CHICA"))
			return true;
		else if (ronda.getNombre().equals("PARES"))
			return true;
		else if (ronda.getNombre().equals("JUEGO"))
			return true;
		
		return true; //PUNTO
		
	}
	
	@Override
	public boolean respuestaEnvite(RondaDeJuego ronda, String msg, List<Command> comandosPosibles) throws OrdagoException{
		System.out.println(msg);
		if (ronda.getNombre().equals("GRANDE"))
			return true;
		else if (ronda.getNombre().equals("CHICA"))
			return true;
		else if (ronda.getNombre().equals("PARES"))
			return true;
		else if (ronda.getNombre().equals("JUEGO"))
			return true;
		return true;	//PUNTO
	}
	
	private void enviteInicialGrande(List<Command> comandosPosibles) {
		int puntos = new PuntuadorMano(mano).puntuarGrande();
		
	}
}
