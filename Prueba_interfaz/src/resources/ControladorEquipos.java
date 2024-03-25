package resources;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class ControladorEquipos {
	@FXML
	private Button btnAtras;
	@FXML
	private Button btnListoEquipos;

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
}
