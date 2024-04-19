package mus.gui.controllers;

import java.io.File;
import java.util.ArrayList;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import mus.exceptions.OrdagoException;
import mus.exceptions.RepartirCartaException;
import mus.exceptions.gameObjectsExceptions.RemoveCartaManoException;
import mus.gui.Gui;
import mus.logic.Game;
import mus.logic.Ronda;
import mus.logic.gameobjects.Carta;
import mus.logic.Ronda;
import javafx.event.ActionEvent;
import mus.view.Messages;

public class ControladorMesa {
	
	private int contadorMus = 0;
	@FXML
	private Button btn_listo;
	@FXML
	private CheckBox c1;
	@FXML
	private CheckBox c2;
	@FXML
	private CheckBox c3;
	@FXML
	private CheckBox c4;
	@FXML
	private Button btnAtras;
	@FXML
	private Button btn_mus;
	@FXML
	private Button btn_cortar;
	@FXML
	private Button btn_empezar;
	@FXML
	private ImageView eq1_jug1_carta1;
	@FXML
	private ImageView eq1_jug1_carta2;
	@FXML
	private ImageView eq1_jug1_carta3;
	@FXML
	private ImageView eq1_jug1_carta4;
	@FXML
	private ImageView eq1_jug2_carta1;
	@FXML
	private ImageView eq1_jug2_carta2;
	@FXML
	private ImageView eq1_jug2_carta3;
	@FXML
	private ImageView eq1_jug2_carta4;
	@FXML
	private ImageView eq2_jug1_carta1;
	@FXML
	private ImageView eq2_jug1_carta2;
	@FXML
	private ImageView eq2_jug1_carta3;
	@FXML
	private ImageView eq2_jug1_carta4;
	@FXML
	private ImageView eq2_jug2_carta1;
	@FXML
	private ImageView eq2_jug2_carta2;
	@FXML
	private ImageView eq2_jug2_carta3;
	@FXML
	private ImageView eq2_jug2_carta4;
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
	@FXML
	private Label label_mus;
	@FXML
	private Pane panel_mus;
	
	
	Game game = Gui.game;
	private Ronda[] rondas;
	
	
	/*
	 @FXML
    private void initialize() {
		 while(!game.hayGanador()) {
			 game.repartir();
			 mostrarPartida();
			 rondas = game.initRondas();
			 jugarRondas();
			 if(!game.hayGanador())
	            	game.sumarPuntos();
		 }
    }
	*/
	
	@FXML
    private void initialize() {
		asignarNombresJugadores();
		mostrarPuntuacion();
		panel_mus.setVisible(false);
		c1.setVisible(false);
		c2.setVisible(false);
		c3.setVisible(false);
		c4.setVisible(false);
		
	}
	@FXML
	private void btn_empezar_clicked() {
		btn_empezar.setVisible(false);
		game.repartir();
		mostrarPartida();	
		panel_mus.setVisible(true);
		mostrarLabelMus(contadorMus);
		btn_listo.setVisible(false);
		
	}
	
	@FXML
	public void mostrarLabelMus(int jug) {
		label_mus.setText(String.format(Messages.MUS, game.getJugadorAt(jug).getNombre()));
	}
	
	
	
	@FXML
	private void btn_mus_clicked() {
		contadorMus++;
		mostrarLabelMus(contadorMus);
        // Verifica si todos los jugadores han hecho clic en el botón
        if (contadorMus == Game.NUM_JUGADORES) {
        	contadorMus = 0;
        	c1.setVisible(true);
    		c2.setVisible(true);
    		c3.setVisible(true);
    		c4.setVisible(true);
    		label_mus.setVisible(false);
    		btn_mus.setVisible(false);
    		btn_cortar.setVisible(false);
    		btn_listo.setVisible(true);
    		btn_listo.setOnAction(arg0 -> {
				try {
					accionBotonListo(arg0);
				} catch (RemoveCartaManoException | RepartirCartaException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			});
            // Realiza la acción deseada si todos los jugadores han hecho clic en el botón "mus"
            System.out.println("Todos los jugadores han hecho clic en 'mus'.");
            // Aquí puedes agregar la lógica que quieras ejecutar cuando todos los jugadores hayan hecho clic en el botón "mus"
        }
		
		
		
		
	}
	
	private void accionBotonListo(ActionEvent event) throws RemoveCartaManoException, RepartirCartaException {
        // Verifica los estados de los CheckBox
        boolean seleccionadoC1 = c1.isSelected();
        if(seleccionadoC1) {
        	game.getJugadorAt(game.pos_mano).getMano().remove(game.getJugadorAt(game.pos_mano).getMano().getCarta(0));
        	game.repartirCarta(game.getJugadorAt(game.pos_mano));     	
        }
        boolean seleccionadoC2 = c2.isSelected();
        if(seleccionadoC2) {
        	game.getJugadorAt(game.pos_mano).getMano().remove(game.getJugadorAt(game.pos_mano).getMano().getCarta(1));
        	game.repartirCarta(game.getJugadorAt(game.pos_mano));
        }
        boolean seleccionadoC3 = c3.isSelected();
        if(seleccionadoC3) {
        	game.getJugadorAt(game.pos_mano).getMano().remove(game.getJugadorAt(game.pos_mano).getMano().getCarta(2));
        	game.repartirCarta(game.getJugadorAt(game.pos_mano));
        }
        boolean seleccionadoC4 = c4.isSelected();
        if(seleccionadoC4) {
        	game.getJugadorAt(game.pos_mano).getMano().remove(game.getJugadorAt(game.pos_mano).getMano().getCarta(3));
        	game.repartirCarta(game.getJugadorAt(game.pos_mano));
        }
        mostrarCarta();
        c1.setVisible(false);
		c2.setVisible(false);
		c3.setVisible(false);
		c4.setVisible(false);
		btn_listo.setVisible(false);

        // Puedes agregar más condiciones o acciones según tus necesidades
    }
	
	@FXML
	private void btn_cortar_clicked() {
		
	}
	
	 private void jugarRondas() {
		 for(Ronda ronda : rondas) {
			 try {
				 ronda.jugar();
			 }
			 catch(OrdagoException e) {
				 ronda.sumarPuntos();
				 break;
			 }
		 }
	 }
	 
	 private void mostrarPartida() {
		 mostrarCarta();
	 }
	 @FXML
	 public void mostrarCarta() {
		
		// String ruta = "C:/Users/dalon/Desktop/UCM/2Âº/GPS/MUS_ElArmaSecreta/compartido/project-mus_gp-elarmasecreta/src/mus/gui/resources/";
		String ruta = "src/mus/gui/resources/";

		ArrayList<Carta> cartas = game.getJugadorAt(1).getMano().getCartas();
		
		File file1 = new File(ruta + cartas.get(0).toString() + ".jpg");
		File file2 = new File(ruta + cartas.get(1).toString() + ".jpg");
		File file3 = new File(ruta + cartas.get(2).toString() + ".jpg");
		File file4 = new File(ruta + cartas.get(3).toString() + ".jpg");
		
		Image imagen1 = new Image(file1.toURI().toString());
		Image imagen2 = new Image(file2.toURI().toString());
		Image imagen3 = new Image(file3.toURI().toString());
		Image imagen4 = new Image(file4.toURI().toString());
		
		eq1_jug1_carta1.setImage(imagen1);
		eq1_jug1_carta2.setImage(imagen2);
		eq1_jug1_carta3.setImage(imagen3);
		eq1_jug1_carta4.setImage(imagen4);
		
		cartas = game.getJugadorAt(3).getMano().getCartas();
		//file1 = new File(ruta + "TraseraC.png");
		//imagen1 = new Image(file1.toURI().toString());
		
		file1 = new File(ruta + cartas.get(0).toString() + ".jpg");
		file2 = new File(ruta + cartas.get(1).toString() + ".jpg");
		file3 = new File(ruta + cartas.get(2).toString() + ".jpg");
		file4 = new File(ruta + cartas.get(3).toString() + ".jpg");
		
		imagen1 = new Image(file1.toURI().toString());
		imagen2 = new Image(file2.toURI().toString());
		imagen3 = new Image(file3.toURI().toString());
		imagen4 = new Image(file4.toURI().toString());
		
		eq1_jug2_carta1.setImage(imagen1);
		eq1_jug2_carta2.setImage(imagen2);
		eq1_jug2_carta3.setImage(imagen3);
		eq1_jug2_carta4.setImage(imagen4);
		
		cartas = game.getJugadorAt(2).getMano().getCartas();
		
		file1 = new File(ruta + cartas.get(0).toString() + ".jpg");
		file2 = new File(ruta + cartas.get(1).toString() + ".jpg");
		file3 = new File(ruta + cartas.get(2).toString() + ".jpg");
		file4 = new File(ruta + cartas.get(3).toString() + ".jpg");
		
		imagen1 = new Image(file1.toURI().toString());
		imagen2 = new Image(file2.toURI().toString());
		imagen3 = new Image(file3.toURI().toString());
		imagen4 = new Image(file4.toURI().toString());
		
		eq2_jug1_carta1.setImage(imagen1);
		eq2_jug1_carta2.setImage(imagen2);
		eq2_jug1_carta3.setImage(imagen3);
		eq2_jug1_carta4.setImage(imagen4);
		
		cartas = game.getJugadorAt(0).getMano().getCartas();
		
		file1 = new File(ruta + cartas.get(0).toString() + ".jpg");
		file2 = new File(ruta + cartas.get(1).toString() + ".jpg");
		file3 = new File(ruta + cartas.get(2).toString() + ".jpg");
		file4 = new File(ruta + cartas.get(3).toString() + ".jpg");
		
		imagen1 = new Image(file1.toURI().toString());
		imagen2 = new Image(file2.toURI().toString());
		imagen3 = new Image(file3.toURI().toString());
		imagen4 = new Image(file4.toURI().toString());
		
		eq2_jug2_carta1.setImage(imagen1);
		eq2_jug2_carta2.setImage(imagen2);
		eq2_jug2_carta3.setImage(imagen3);
		eq2_jug2_carta4.setImage(imagen4);
		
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
            // Parent root = FXMLLoader.load(new File("C:/Users/dalon/Desktop/UCM/2Âº/GPS/MUS_ElArmaSecreta/compartido/project-mus_gp-elarmasecreta/src/mus/gui/escenas/equipos.fxml").toURI().toURL());
            Parent root = FXMLLoader.load(new File("src/mus/gui/escenas/equipos.fxml").toURI().toURL());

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
	private void checkBox1() {
		
	}
	
	private void checkBox2() {
		
	}
	
	private void checkBox3() {
		
	}
	
	private void checkBox4() {
		
	}
}
