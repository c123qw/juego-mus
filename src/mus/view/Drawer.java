package mus.view;

import java.util.List;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import javafx.stage.Stage;
import mus.control.ControllerInterfaz;
import mus.control.commands.Command;
import mus.logic.GameControl;
import mus.logic.Ronda;
import mus.logic.gameobjects.Carta;
import mus.logic.gameobjects.Equipo;
import mus.logic.gameobjects.Jugador;

public class Drawer {
	private Stage stage;
	private Scene scene;
	private Parent root;
	private ControllerInterfaz controller;
	
	public Drawer() {}
	
	public Drawer(ControllerInterfaz controller, Stage stage) {
		this.controller = controller;
		this.stage = stage;
		root = new AnchorPane();
		scene = new Scene(root);
		this.stage.setScene(scene);
		this.stage.setTitle("Mus-ElArmaSecreta");
		this.stage.show();
	}
	
	public void updateScene(Parent root) {
		this.root = root;
		scene.setRoot(root);
	}
	
	public void updateNombres() {
		updateNombresEquipos();
		updateNombresJugadores();
	}
	
	public void updateCartas() {
		for (Jugador j : controller.getJugadores())
			updateCartasJugador(j);
	}
	
	public void updateRonda() {
		Label label = (Label) getPaneMarcador().lookup("#ronda");
		String new_text = String.valueOf(controller.getRondaActual().getNombre().charAt(0));
		updateLabelText(label, new_text);
	}
	
	public void updateMarcador() {
		for (Equipo e : controller.getEquipos()){
			Label puntos_equipo = (Label) getPaneMarcador().lookup(String.format("#puntos_eq%s", String.valueOf(e.getNumEquipo())));
			String new_text = String.valueOf(e.getPuntuacion());
			updateLabelText(puntos_equipo, new_text);
			
			Label vacas_equipo = (Label) getPaneMarcador().lookup(String.format("#vacas_eq%s", String.valueOf(e.getNumEquipo())));
			new_text = String.valueOf(e.getVacas());
			updateLabelText(vacas_equipo, new_text);
		}
	}
	
	public void borrarCondicionada() {
		for(Jugador j : controller.getJugadores()) {
			Label condicionada = (Label) getPaneJugador(j).lookup(String.format("#info_condicionada%s", j.getNumJugador()));
			condicionada.setVisible(false);
		}
	}
	
	public void mostrarCondicionada() {
		for(Jugador j : controller.getJugadores()) {
			Label condicionada = (Label) getPaneJugador(j).lookup(String.format("#info_condicionada%s", j.getNumJugador()));
			condicionada.setVisible(true);
			boolean tieneRonda = controller.getRondaActual().getNombre() == "PARES" ? j.tienePares() : j.tieneJuego();
			String new_text = String.format("%s tiene %s", tieneRonda ? "SI" : "NO", controller.getRondaActual().getNombre());
			updateLabelText(condicionada, new_text);
			condicionada.setVisible(true);
		}
	}
	
	public void pedirComando(GameControl game, Ronda ronda, Jugador jugador, String msg, List<Command> availableCommands) {
		VBox vbox = setCommandSpace(String.format(msg, jugador.getNombre()));
		HBox hbox = new HBox(10);
		vbox.getChildren().add(hbox);
	    for (Command c : availableCommands) {
	        Node node = c.parse(root, vbox, c, game, ronda, jugador);
	        hbox.getChildren().add(node);
	    }
	    vbox.setAlignment(Pos.CENTER);
	    hbox.setAlignment(Pos.CENTER);
		vbox.setLayoutX(230);
		vbox.setLayoutY(170);
	    ((AnchorPane)root).getChildren().add(vbox);
	}
	
	public void showAction(Jugador jugador, String msg) {
		HBox viñeta = new HBox();
		viñeta.setPrefWidth(100);
		viñeta.setPrefHeight(50);
        //viñeta.setLayoutX(480);
        //viñeta.setLayoutY(60);
        viñeta.setLayoutX(jugador.getNumJugador() < 2 ? 480 : 40);
        viñeta.setLayoutY((jugador.getNumJugador() == 0 || jugador.getNumJugador() == 3)? 350 : 50);
        viñeta.setAlignment(Pos.CENTER);
        viñeta.setStyle("-fx-background-color: #ffffff;");
        
        Text action = new Text(msg);
        action.setTextAlignment(TextAlignment.CENTER);
        action.setFont(Font.font("Arial", FontWeight.BOLD, 10));
        action.setFill(Color.BLACK);
        
        viñeta.getChildren().add(action);
        
        ((AnchorPane)root).getChildren().add(viñeta);
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(2), event -> {
        	((AnchorPane)root).getChildren().remove(viñeta);
        }));
        timeline.play();
	}
	
	public void showGanador(Equipo ganador) {
		Alert alert = new Alert(AlertType.INFORMATION);
        alert.setHeaderText("¡Felicidades!");
        alert.setContentText("El equipo " + ganador.getNombre() + " ha ganado la partida.");
        ButtonType botonNuevaPartida = new ButtonType("Nueva Partida");
        alert.getButtonTypes().clear();
        alert.getButtonTypes().addAll(botonNuevaPartida, ButtonType.CANCEL);
        alert.showAndWait().ifPresent(response -> {
            if (response == botonNuevaPartida) {
            	controller.nuevaPartida();
            }
        });
	}
	
	public void nuevaMano() {
		VBox vbox = new VBox(10);
		Label label = new Label();
		label.setText("PULSA EL BOTON PARA JUGAR UNA NUEVA MANO");
		Button button = new Button("NUEVA MANO");
        button.setOnAction(event -> {
        	updateMarcador();
        	controller.jugarPartida();
            ((AnchorPane)root).getChildren().remove(vbox);
        });
		vbox.getChildren().add(label);
		vbox.getChildren().add(button);
	    vbox.setAlignment(Pos.CENTER);
		vbox.setLayoutX(200);
		vbox.setLayoutY(170);
	    ((AnchorPane)root).getChildren().add(vbox);
	}
	
	private void updateNombresEquipos() {
		for (Equipo e : controller.getEquipos()){
			Label nombre_equipo = (Label) getPaneMarcador().lookup(String.format("#nombre_eq%s", String.valueOf(e.getNumEquipo())));
			String new_text = e.getNombre();
			updateLabelText(nombre_equipo, new_text);
		}
	}
	
	private void updateNombresJugadores() {
		for (Jugador j : controller.getJugadores()){
			Label nombre_jugador = (Label) getPaneJugador(j).lookup(String.format("#nombre_jugador%s", j.getNumJugador()));
			String new_text = j.getNombre();
			updateLabelText(nombre_jugador, new_text);
		}
	}
	
	private void updateLabelText(Label label, String new_text) {
		label.setText(new_text);
	}
	
	private void updateCartasJugador(Jugador jugador) {
		Node pane_cartas = (Node) getPaneJugador(jugador).lookup(String.format("#pane_cartas%s", jugador.getNumJugador()));
		for (int i = 0; i < jugador.getNumCartas(); i++) {
			Carta carta = jugador.getMano().getCarta(i);
			String numero = String.valueOf(carta.getNumero());
			String palo = String.valueOf(String.valueOf(carta.getPalo()).charAt(0));
			ImageView carta_img = (ImageView) pane_cartas.lookup(String.format("#carta_%s%s", jugador.getNumJugador(), String.valueOf(i)));
			carta_img.setImage(new Image(String.format("/mus/gui/resources/%s%s.jpg", numero, palo)));
		}
	}
	
	private Node getPaneMarcador() {
		return (Node) root.lookup("#pane_marcador");
	}
	
	private Node getPaneJugadores() {
		return (Node) root.lookup("#pane_jugadores");
	}
	
	private Node getPaneJugador(Jugador jugador) {		
		return (Node) getPaneJugadores().lookup(String.format("#pane_jugador%s", String.valueOf(jugador.getNumJugador())));
	}
	
	private VBox setCommandSpace(String msg) {
		VBox vbox = new VBox(10);
		vbox.setAlignment(Pos.CENTER);
		Label label = new Label(msg);
		vbox.getChildren().add(label);
		label.setTextFill(Color.WHITE);
	    label.setAlignment(Pos.CENTER);
	    return vbox;
	}
	
	public void esperar() {
	    /*PauseTransition pausa = new PauseTransition(Duration.seconds(2)); // Duración de 2 segundos
	    pausa.setOnFinished(event -> {
	    	
	    });
	    pausa.play(); // Inicia la pausa
	    */
	}
}
