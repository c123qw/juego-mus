package mus.gui.controllers;

import java.io.File;
import java.util.ArrayList;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import mus.gui.Gui;
import mus.logic.Game;
import mus.logic.gameobjects.Carta;
import mus.logic.gameobjects.Mano;

public class ControladorMesa {
	@FXML
	private Button btnAtras;
	@FXML
	private ImageView carta1;
	@FXML
	private ImageView carta2;
	@FXML
	private ImageView carta3;
	@FXML
	private ImageView carta4;
	@FXML
	private Label label_eq1_jug1;
	@FXML
	private Label label_eq1_jug2;
	@FXML
	private Label label_eq2_jug1;
	@FXML
	private Label label_eq2_jug2;
	@FXML
	private Label puntuacion_eq1;
	@FXML
	private Label puntuacion_eq2;
	
	Game game = Gui.game;
	
	 @FXML
    private void initialize() {
		game.repartir();
        mostrarCarta();
        asignarNombresJugadores();
        mostrarPuntuacion();
    }
	 @FXML
	public void mostrarCarta() {
		 
		ArrayList<Carta> cartas = game.getJugadorAt(0).getMano().getCartas();
		
		String ruta = "C:/Users/dalon/Desktop/UCM/2º/GPS/MUS_ElArmaSecreta/compartido/project-mus_gp-elarmasecreta/src/mus/gui/resources/";
		
		File file1 = new File(ruta + cartas.get(0).toString() + ".jpg");
		File file2 = new File(ruta + cartas.get(1).toString() + ".jpg");
		File file3 = new File(ruta + cartas.get(2).toString() + ".jpg");
		File file4 = new File(ruta + cartas.get(3).toString() + ".jpg");
		
		Image imagen1 = new Image(file1.toURI().toString());
		Image imagen2 = new Image(file2.toURI().toString());
		Image imagen3 = new Image(file3.toURI().toString());
		Image imagen4 = new Image(file4.toURI().toString());
		
		carta1.setImage(imagen1);
		carta2.setImage(imagen2);
		carta3.setImage(imagen3);
		carta4.setImage(imagen4);
		
	}
	 
	 private void asignarNombresJugadores() {
		 label_eq1_jug1.setText(game.getJugadorAt(0).getNombre());
		 label_eq2_jug1.setText(game.getJugadorAt(1).getNombre());
		 label_eq1_jug2.setText(game.getJugadorAt(2).getNombre());
		 label_eq2_jug2.setText(game.getJugadorAt(3).getNombre());
	 }
	 
	 public void mostrarPuntuacion() {
		 puntuacion_eq1.setText(String.valueOf(game.getPuntuacionEquipo1()));
		 puntuacion_eq2.setText(String.valueOf(game.getPuntuacionEquipo2()));
	 }
	

    @FXML
    private void atrasButtonClicked() {
    	try {
            // Cargar la segunda escena desde el archivo FXML
            Parent root = FXMLLoader.load(new File("C:/Users/dalon/Desktop/UCM/2º/GPS/MUS_ElArmaSecreta/compartido/project-mus_gp-elarmasecreta/src/mus/gui/escenas/equipos.fxml").toURI().toURL());

            // Crear una nueva escena con la segunda escena
            Scene newScene = new Scene(root);

            // Obtener el Stage actual
            Stage stage = (Stage) btnAtras.getScene().getWindow();

            // Establecer la nueva escena en el Stage
            stage.setScene(newScene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
