package mus.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import mus.logic.Game;
import mus.control.Controller;

public class Gui extends Application {
	
	public static Controller controller;
	public static Game game;

    @Override
    public void start(Stage primaryStage) throws Exception {
    	controller = new Controller();
    	game = new Game(controller);
    	 // Cargar el archivo FXML de la primera escena
        FXMLLoader loader = new FXMLLoader(getClass().getResource("escenas/menu.fxml"));
        Parent root = loader.load();

        // Crear la escena
        Scene scene = new Scene(root);

        // Establecer la escena en la ventana principal
        primaryStage.setScene(scene);
        primaryStage.setTitle("Mus-ElArmaSecreta");
        primaryStage.show();
    }
    
    public Game getGame() {
    	return game;
    }
    
    public static void reiniciarGame() {
    	game = new Game(controller);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
