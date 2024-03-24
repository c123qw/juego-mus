package mus.gui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class MainGUI extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("MUS, EL ARMA SECRETA");

        // Crear imagen de fondo
        Image fondo = new Image("file:///C:/Users/mario/Downloads/mus.png"); // Ruta de la imagen
        ImageView fondoView = new ImageView(fondo);

        // Botón para iniciar el juego
        Button btnJugar = new Button("Jugar");
        btnJugar.setOnAction(e -> {
            iniciarJuego(primaryStage);
        });

        // Botón para mostrar los créditos y reglas del juego
        Button btnCreditos = new Button("Créditos y Reglas");
        btnCreditos.setOnAction(e -> {
            mostrarCreditos();
        });

        HBox hbox = new HBox(10);
        hbox.setAlignment(Pos.CENTER);
        hbox.getChildren().addAll(btnJugar, btnCreditos);

        // Aplicar la imagen de fondo al StackPane
        StackPane root = new StackPane();
        root.getChildren().addAll(fondoView, hbox);

        Scene scene = new Scene(root, 600, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Método para iniciar el juego
    private void iniciarJuego(Stage primaryStage) {
        // Aquí deberías iniciar la partida de Mus
        // Por ejemplo, puedes crear una nueva ventana o cargar otra escena con el juego
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Iniciar Juego");
        alert.setHeaderText(null);
        alert.setContentText("Iniciar juego de Mus aquí");
        alert.showAndWait();
    }

    // Método para mostrar los créditos y reglas del juego
    private void mostrarCreditos() {
        // Aquí deberías mostrar una ventana o diálogo con los créditos y reglas del juego
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Créditos y Reglas");
        alert.setHeaderText("Créditos y Reglas del juego");
        alert.setContentText("Bienvenido al juego del MUS, EL ARMA SECRETA");
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
