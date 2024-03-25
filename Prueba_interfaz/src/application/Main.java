package application;

import javafx.application.Application;
import resources.ControladorJugar;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
    	 // Cargar el archivo FXML de la primera escena
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/resources/menu.fxml"));
        Parent root = loader.load();

        // Obtener el controlador de eventos de la primera escena si es necesario
        ControladorJugar controller = loader.getController();

        // Crear la escena
        Scene scene = new Scene(root);

        // Establecer la escena en la ventana principal
        primaryStage.setScene(scene);
        primaryStage.setTitle("Título de tu aplicación");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

