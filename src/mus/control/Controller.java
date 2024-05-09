package mus.control;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import mus.control.commands.Command;
import mus.logic.Game;
import mus.logic.GameControl;
import mus.logic.Ronda;
import mus.logic.gameobjects.Equipo;
import mus.logic.gameobjects.Jugador;
import mus.view.Drawer;

public class Controller implements ControlerJuego, ControllerInterfaz{
	private GameControl game;
	private Drawer drawer;

	public Controller() {}
	
	//Métodos de la interfaz ControllerGame
	public void jugarPartida() {
		game.jugarPartida();
	}

	public void nuevaMano() {
		drawer.nuevaMano();
	}
	
	public void pedirComando(Ronda ronda, Jugador jugador, String msg, List<Command> availableCommands) {
		drawer.pedirComando(game, ronda, jugador, msg, availableCommands);
	}
	
	public void updateCartas() {
		drawer.updateCartas();
	}
	
	public void updateMarcador() {
		drawer.updateMarcador();
	}
	
	public void mostrarCondicionada() {
		drawer.mostrarCondicionada();
	}
	
	public void borrarCondicionada() {
		drawer.borrarCondicionada();
	}
	
	public void showGanador(Equipo ganador) {
		drawer.showGanador(ganador);
	}
	
	public void updateRonda() {
		drawer.updateRonda();
	}
	
	public void showAction(Jugador jugador, String msg) {
		drawer.showAction(jugador, msg);
	}
	
	public void esperar() {
		drawer.esperar();
	}
	
	
	//Métodos de la interfaz ControllerInterfaz
	public ArrayList<Jugador> getJugadores() {
		return game.getJugadores();
	}
	
	public ArrayList<Equipo> getEquipos() {
		return game.getEquipos();
	}
	
	public Ronda getRondaActual() {
		return game.getRondaActual();
	}
	
	public void nuevaPartida(){
		try{
			updateScene((new FXMLLoader(getClass().getResource("/mus/gui/escenas/menu.fxml"))).load());
		}catch(IOException ioe) {
			ioe.printStackTrace();
		}
	}

	
	//Métodos para GUI
	public void setDrawer(Drawer drawer) {
		this.drawer = drawer;
	}
	
	public void run()  throws IOException {
		showMenu();
	}
	
	//Métodos para los controladores del menu
	public void updateScene(Parent root) {
		drawer.updateScene(root);
	}
	
	public void initGame(Equipo e1, Equipo e2, Jugador j11, Jugador j12, Jugador j21, Jugador j22) throws IOException{
		game = new Game(this, e1, e2, j11, j12, j21, j22);
		updateScene((new FXMLLoader(getClass().getResource("/mus/gui/escenas/mesa.fxml"))).load());
		updateNombres();
	}
	
	//Métodos auxiliares privados
	private void showMenu() throws IOException  {
		updateScene(new FXMLLoader(getClass().getResource("../gui/escenas/menu.fxml")).load());
	}

	private void updateNombres() {
		drawer.updateNombres();
	}
}