package mus.gui.controllers;

import java.io.File;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class ControladorMesa {
	@FXML
	private Button btnAtras;
	@FXML
	private ImageView carta1;
	
	
	
	 @FXML
    private void initialize() {
        // Función que deseas llamar al inicializar el controlador 2
        mostrarCarta();
    }
	 @FXML
	public void mostrarCarta() {
		String texto1 = "oros1";
		
		String ruta = "C:/Users/dalon/Desktop/UCM/2º/GPS/MUS_ElArmaSecreta/compartido/project-mus_gp-elarmasecreta/src/mus/gui/resources/" + texto1 + ".jpg";
		File file = new File(ruta);
		
		Image imagen = new Image(file.toURI().toString());
		carta1.setImage(imagen);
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
