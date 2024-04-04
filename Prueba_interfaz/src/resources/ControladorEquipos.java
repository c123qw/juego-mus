package resources;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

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
	

    @FXML
    private void atrasButtonClicked() {
    	try {
            // Cargar la segunda escena desde el archivo FXML
            Parent root = FXMLLoader.load(getClass().getResource("menu.fxml"));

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
    
    @FXML
    private void listoButtonClicked() {
    	try {
    		leerNombresJugadores();
            // Cargar la segunda escena desde el archivo FXML
            Parent root = FXMLLoader.load(getClass().getResource("mesa.fxml"));

            // Crear una nueva escena con la segunda escena
            Scene newScene = new Scene(root);

            // Obtener el Stage actual
            Stage stage = (Stage) btnListoEquipos.getScene().getWindow();

            // Establecer la nueva escena en el Stage
            stage.setScene(newScene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void leerNombresJugadores() {
    	String eq1jug1 = txt_eq1jug1.getText();
    	String eq1jug2 = txt_eq1jug2.getText();
    	String eq2jug1 = txt_eq2jug1.getText();
    	String eq2jug2 = txt_eq2jug2.getText();
    	
    	System.out.println("Texto guardado: " + eq1jug1);
    	System.out.println("Texto guardado: " + eq1jug2);
    }
}
