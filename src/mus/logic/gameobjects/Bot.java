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
	private int exigencia_cortar;	//Mucha exigencia corta poco
	private int farolero;
	private int negrero;	//Porcentaje de probabilidad de darse mus negro
	private int pGrande;
	private int pChica;
	private int pPares;
	private int pJuego;
	private int pPunto;
	private PuntuadorMano pm;
	public Bot(GameUser game, Equipo equipo, String nombre, int farolero, int negrero, int pGrande, int pChica, int pPares, int pJuego, int pPunto) {
		super(game, equipo, nombre);
		this.farolero = farolero;
		this.negrero = negrero;
		this.pGrande = pGrande;
		this.pChica = pChica;
		this.pPares = pPares;
		this.pJuego = pJuego;
		this.pPunto = pPunto;
		pm = new PuntuadorMano(mano);
	}
	
	@Override
	public boolean quiereMus(RondaDeJuego ronda, String msg, List<Command> comandosPosibles){
		System.out.println(msg);
		int puntuacion = pGrande * (pm.puntuarGrande()/493) + 
				pChica * (pm.puntuarChica()/493) + 
				pPares * (pm.puntuarPares()/52) + 
				pJuego * (pm.puntuarJuego()/11) + 
				pPunto * (pm.puntuarPunto()/30);
		
		
		
		if(puntuacion > exigencia_cortar && new Random(System.currentTimeMillis()).nextDouble() > negrero)
			return game.cortar();
		else
			return game.mus();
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
			if(pm.puntuarGrande() / 493 > 0.5) {
				return game.envidar(ronda, this, 2);
			}
			else {
				return game.pasar();
			}
		else if (ronda.getNombre().equals("CHICA"))
			if(pm.puntuarChica() / 493 > 0.5) return game.envidar(ronda, this, 2);
		else if (ronda.getNombre().equals("PARES"))
			if(pm.puntuarPares() / 52 > 0.5) return game.envidar(ronda, this, 2);
		else if (ronda.getNombre().equals("JUEGO"))
			if(pm.puntuarJuego() / 11 > 0.5) return game.envidar(ronda, this, 2);
		
		if(pm.puntuarPunto() / 30 > 0.5) return game.envidar(ronda, this, 2);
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
}
