package mus.gui.controllers;

import java.io.File;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import mus.gui.Gui;

public class ControladorOpciones {
	@FXML
	private Button btnReiniciar;
	
	@FXML
	private Button btnSalir;
	
	@FXML
	private void btn_reiniciar_clicked() {
		try {
			Gui.reiniciarGame();
            // Cargar la segunda escena desde el archivo FXML
            // Parent root = FXMLLoader.load(new File("C:/Users/dalon/Desktop/UCM/2º/GPS/MUS_ElArmaSecreta/compartido/project-mus_gp-elarmasecreta/src/mus/gui/escenas/equipos.fxml").toURI().toURL());
            Parent root = FXMLLoader.load(new File("src/mus/gui/escenas/equipos.fxml").toURI().toURL());

            // Crear una nueva escena con la segunda escena
            Scene newScene = new Scene(root);

            // Obtener el Stage actual
            Stage stage = (Stage) btnReiniciar.getScene().getWindow();

            // Establecer la nueva escena en el Stage
            stage.setScene(newScene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
	
	@FXML
	private void btn_salir_clicked() {
        
		Platform.exit();
	}
	
}
