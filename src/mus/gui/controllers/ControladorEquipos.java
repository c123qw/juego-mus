package mus.gui.controllers;

import java.io.IOException;
import java.util.Random;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import mus.control.Controller;
import mus.logic.gameobjects.Bot;
import mus.logic.gameobjects.Equipo;
import mus.logic.gameobjects.Jugador;
import mus.gui.Gui;

public class ControladorEquipos {
	@FXML
	private Button btnAtras;
	@FXML
	private Button btnListoEquipos;
	@FXML
	private TextField txt_eq1jug1;
	@FXML
	private TextField txt_eq1jug2;
	@FXML
	private TextField txt_eq2jug1;
	@FXML
	private TextField txt_eq2jug2;
	
	private Controller controller = Gui.controller;
	

    @FXML
    private void atrasButtonClicked()throws IOException {
    	controller.updateScene((new FXMLLoader(getClass().getResource("/mus/gui/escenas/menu.fxml"))).load());
    }
    
    @FXML
    private void listoButtonClicked(ActionEvent event) throws IOException {
    	Equipo equipo1 = new Equipo(String.format("equipo 1 (%s-%s)", txt_eq1jug1.getText(), txt_eq1jug2.getText()), 1);
		Equipo equipo2 = new Equipo(String.format("equipo 2 (%s-%s)", txt_eq2jug2.getText(), txt_eq2jug2.getText()), 2);
		
		Jugador j11 = initJugador(equipo1, txt_eq1jug1.getText(), 0);
		Jugador j12 = initJugador(equipo1, txt_eq1jug2.getText(), 2);
		Jugador j21 = initJugador(equipo2, txt_eq2jug1.getText(), 1);
		Jugador j22 = initJugador(equipo2, txt_eq2jug2.getText(), 3);
		
		controller.initGame(equipo1, equipo2, j11, j12, j21, j22);
		controller.jugarPartida();
    }
    
    private Jugador initJugador(Equipo equipo, String nombre, int num_jugador) {
    	if(nombre.equals("bot"))		return new Bot(equipo, String.format("bot%s", num_jugador), num_jugador, getRandom(), getRandom(), getRandom(), getRandom(), 0.25, 0.1, 0.3, 0.3, 0.1);
		else							return new Jugador(equipo, nombre, num_jugador);
    }
    
    
	private double getRandom() {
		return new Random(System.currentTimeMillis()).nextDouble();
	}
}
