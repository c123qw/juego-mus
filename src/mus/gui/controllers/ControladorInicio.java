package mus.gui.controllers;

import java.io.File;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;

public class ControladorInicio {
	@FXML
	private Button btnJugar;
	
	@FXML
	private Button btnReglas;

    @FXML
    private void jugarButtonClicked() {
    	try {
            // Cargar la segunda escena desde el archivo FXML
    		Parent root = FXMLLoader.load(new File("src/mus/gui/escenas/equipos.fxml").toURI().toURL());
    		
            // Crear una nueva escena con la segunda escena
            Scene secondScene = new Scene(root);

            // Obtener el Stage actual
            Stage stage = (Stage) btnJugar.getScene().getWindow();

            // Establecer la nueva escena en el Stage
            stage.setScene(secondScene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void reglasButtonClicked() {
    	try {
            // Cargar la segunda escena desde el archivo FXML
    		Parent root = FXMLLoader.load(new File("src/mus/gui/escenas/creditos.fxml").toURI().toURL());
    		
            // Crear una nueva escena con la segunda escena
            Scene secondScene = new Scene(root);

            // Obtener el Stage actual
            Stage stage = (Stage) btnReglas.getScene().getWindow();

            // Establecer la nueva escena en el Stage
            stage.setScene(secondScene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
