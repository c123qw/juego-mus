package mus.gui.controllers;

import java.io.File;
import java.util.ArrayList;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import mus.exceptions.OrdagoException;
import mus.exceptions.RepartirCartaException;
import mus.exceptions.gameObjectsExceptions.RemoveCartaManoException;
import mus.gui.Gui;
import mus.logic.Chica;
import mus.logic.Game;
import mus.logic.GameRondas;
import mus.logic.Grande;
import mus.logic.Juego;
import mus.logic.Mus;
import mus.logic.Pares;
import mus.logic.Punto;
import mus.logic.Ronda;
import mus.logic.RondaCondicionada;
import mus.logic.RondaDeJuego;
import mus.logic.gameobjects.Carta;
import mus.logic.gameobjects.Jugador;
import mus.logic.Ronda;
import javafx.event.ActionEvent;
import mus.view.Messages;

public class ControladorMesa {
	
	private int pos_actual;
	
	private boolean paresComprobado;
	private boolean juegoComprobado;
	private boolean seJuegaPunto;
	private static final int ENVITE_POR_DEFECTO = 2;
	
	private int mano_anterior = 0;
	private int nueva_mano = 1;
	
	private RondaDeJuego ronda;
	private RondaCondicionada ronda_pares, ronda_juego;
	
	private int cont_ronda = 0;
	
	String[] rondas = {"M","G", "C","P", "J","PT"};
	
	@FXML
	private Label label_sin_juego_11;
	@FXML
	private Label label_sin_juego_12;
	@FXML
	private Label label_sin_juego_21;
	@FXML
	private Label label_sin_juego_22;
	
	@FXML
	private Label label_sin_pares_11;
	@FXML
	private Label label_sin_pares_12;
	@FXML
	private Label label_sin_pares_21;
	@FXML
	private Label label_sin_pares_22;
	
	@FXML
	private Label label_ronda;
	@FXML
	private Button btn_ver;
	
	private Button antepenultimoBotonClickeado = null;
	private Button ultimoBotonClickeado = null;
	private Button penultimoBotonClickeado = null;
	@FXML
	private Label label_grande;
	@FXML
	private Label label_chica;
	@FXML
	private Label label_pares;
	@FXML
	private Label label_juego_punto;
	
	@FXML
	private Label label_punuacion_ronda;
	@FXML
	private Rectangle cuadro_puntuaciones;
	@FXML
	private TextField numero_envite;
	@FXML
	private Button btn_envidar;
	@FXML
	private Button btn_envidar_mas;
	@FXML
	private Button btn_pasar;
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
	private Button btnOpciones;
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

	private RondaDeJuego ronda_grande;

	private RondaDeJuego ronda_chica;

	private RondaDeJuego ronda_punto;



	
	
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
		pos_actual = 0;
		
		asignarNombresJugadores();
		mostrarPuntuacion();
		panel_mus.setVisible(false);
		c1.setVisible(false);
		c2.setVisible(false);
		c3.setVisible(false);
		c4.setVisible(false);
		label_ronda.setVisible(false);
		label_sin_pares_11.setVisible(false);
		label_sin_pares_12.setVisible(false);
		label_sin_pares_21.setVisible(false);
		label_sin_pares_22.setVisible(false);
		label_sin_juego_11.setVisible(false);
		label_sin_juego_12.setVisible(false);
		label_sin_juego_21.setVisible(false);
		label_sin_juego_22.setVisible(false);
		
	}
	@FXML
	private void btn_empezar_clicked() {
		ultimoBotonClickeado = btn_empezar;
		btn_empezar.setVisible(false);
		game.repartir();
		mostrarPartida();	
		panel_mus.setVisible(true);
		mostrarLabelMus(pos_actual);
		btn_listo.setVisible(false);
		btn_envidar.setVisible(false);
		btn_envidar_mas.setVisible(false);
		btn_pasar.setVisible(false);
		numero_envite.setVisible(false);
		btn_ver.setVisible(false);
		label_ronda.setVisible(true);
		label_grande.setVisible(false);
		label_chica.setVisible(false);
		label_pares.setVisible(false);
		label_juego_punto.setVisible(false);
		label_punuacion_ronda.setVisible(false);
		cuadro_puntuaciones.setVisible(false);
		
	}
	
	@FXML
	public void mostrarLabelMus(int jug) {
		label_mus.setText(game.getJugador(jug).getNombre());
	}
	
	
	
	@FXML
	private void btn_mus_clicked() {
		antepenultimoBotonClickeado = penultimoBotonClickeado;
		penultimoBotonClickeado = ultimoBotonClickeado;
		ultimoBotonClickeado = btn_mus;
		pos_actual++;	
		if(pos_actual == Game.NUM_JUGADORES)
			pos_actual = 0;
		mostrarLabelMus(pos_actual);
        // Verifica si todos los jugadores han hecho clic en el bot�n
        if (pos_actual == mano_anterior) {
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
        }
	
	}
	
	private void accionBotonListo(ActionEvent event) throws RemoveCartaManoException, RepartirCartaException {
        // Verifica los estados de los CheckBox
		if (ultimoBotonClickeado == btn_mus) {
	        after_mus();
	        
		}

        
    }
	
	@FXML
	private void btn_cortar_clicked() throws OrdagoException {
		antepenultimoBotonClickeado = penultimoBotonClickeado;
		penultimoBotonClickeado = ultimoBotonClickeado;
		ultimoBotonClickeado = btn_cortar;
		pos_actual = mano_anterior;
		System.out.println(pos_actual);
		paresComprobado = false;
		juegoComprobado = false;
		btn_mus.setVisible(false);
		btn_cortar.setVisible(false);
		btn_listo.setVisible(false);
		btn_envidar.setVisible(true);
		btn_envidar_mas.setVisible(true);
		btn_pasar.setVisible(true);
		numero_envite.setVisible(true);
		ronda_grande = new Grande((GameRondas)	game);
		ronda_chica = new Chica((GameRondas)	game);
		ronda_pares = new Pares((GameRondas)	game);
		ronda_juego = new Juego((GameRondas)	game);
		ronda_punto = new Punto((GameRondas)	game);
		btn_ver.setVisible(false);
		mostrarLabelMus(pos_actual);
		cont_ronda++;
        label_ronda.setText(rondas[cont_ronda]);
        System.out.println(pos_actual);
        seJuegaPunto = false;
	}
	
	@FXML
	private void btn_envidar_clicked() throws OrdagoException {
		antepenultimoBotonClickeado = penultimoBotonClickeado;
		penultimoBotonClickeado = ultimoBotonClickeado;
		ultimoBotonClickeado = btn_envidar;
		System.out.println(pos_actual);
		jugarRonda();
		btn_envidar.setVisible(false);
		btn_ver.setVisible(true);
		if(pos_actual == mano_anterior) {
			pos_actual++;
			if(pos_actual == Game.NUM_JUGADORES)
				pos_actual = 0;
			mostrarLabelMus(pos_actual);
		}
		
		else if(Math.abs(pos_actual - mano_anterior) == 3) {
			pos_actual = mano_anterior;
			mostrarLabelMus(pos_actual);
		}
		else{
			pos_actual--;
			if(pos_actual == -1)
				pos_actual = game.NUM_JUGADORES-1;
			mostrarLabelMus(pos_actual);
		}
		mostrarLabelMus(pos_actual);
		
		
		if(!noPares())
			tenerJuego();
	}
	
	@FXML
	private void btn_envidar_mas_clicked() throws OrdagoException {
		antepenultimoBotonClickeado = penultimoBotonClickeado;
		penultimoBotonClickeado = ultimoBotonClickeado;
		ultimoBotonClickeado = btn_envidar_mas;
		btn_envidar.setVisible(false);		
		jugarRonda();
		System.out.println(numero_envite.getText());
		numero_envite.setText("");
		System.out.println(numero_envite.getText());

	   	//game.envidar(ronda, game.getJugadorAt(pos_actual), Integer.parseInt(numero_envite.getText()));
	   	btn_ver.setVisible(true);
		btn_envidar_mas.setVisible(true);
		btn_pasar.setVisible(true);
		if(pos_actual == mano_anterior) {
			pos_actual++;
			if(pos_actual == Game.NUM_JUGADORES)
				pos_actual = 0;
			mostrarLabelMus(pos_actual);
		}
		else if(Math.abs(pos_actual - mano_anterior) == 3) {
			pos_actual = mano_anterior;
			mostrarLabelMus(pos_actual);
		}
		else{
			pos_actual--;
			if(pos_actual == -1)
				pos_actual = game.NUM_JUGADORES-1;
			mostrarLabelMus(pos_actual);
		}
		
		if(!noPares())
			tenerJuego();
		
	}
	
	@FXML
	private void btn_pasar_clicked() throws OrdagoException {
		antepenultimoBotonClickeado = penultimoBotonClickeado;
		penultimoBotonClickeado = ultimoBotonClickeado;
		ultimoBotonClickeado = btn_pasar;
		
		jugarRonda();
		if (((ultimoBotonClickeado == btn_pasar) && (penultimoBotonClickeado == btn_envidar)) || ((ultimoBotonClickeado == btn_pasar) && (penultimoBotonClickeado == btn_envidar_mas))) {
			pos_actual += 2;
			if(pos_actual >= Game.NUM_JUGADORES)
				pos_actual = pos_actual % Game.NUM_JUGADORES;
	        mostrarLabelMus(pos_actual);

		}
		else {
	        pos_actual++;	        
	        if(rondas[cont_ronda] == "J") 
				siguienteJugadorConJuego(pos_actual);
	        else if (rondas[cont_ronda] == "P")
	        	siguienteJugadorConPares(pos_actual);
	        
	        if(pos_actual == Game.NUM_JUGADORES)
				pos_actual = 0;
	        mostrarLabelMus(pos_actual);
	        if(pos_actual == mano_anterior) {
	        	btn_envidar.setVisible(true);
	    		btn_envidar_mas.setVisible(true);
	    		btn_pasar.setVisible(true);
	    		btn_ver.setVisible(false);
	    		aumentar_ronda();
	        }
	        
		}
		
		if(!noPares())
			tenerJuego();
		mostrarPuntuacion();
	}
	
	@FXML
	private void btn_ver_clicked() throws OrdagoException {
		antepenultimoBotonClickeado = penultimoBotonClickeado;
		penultimoBotonClickeado = ultimoBotonClickeado;
		ultimoBotonClickeado = btn_ver;
		jugarRonda();
		btn_ver.setVisible(false);
		btn_envidar.setVisible(true);
		aumentar_ronda();
        
		if(!noPares())
			System.out.println(cont_ronda);
			tenerJuego();
	}
/*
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
*/	 
	 private void mostrarPartida() {
		 mostrarCartas();
	 }
	 @FXML
	 public void mostrarCartas() {
		
		// String ruta = "C:/Users/dalon/Desktop/UCM/2º/GPS/MUS_ElArmaSecreta/compartido/project-mus_gp-elarmasecreta/src/mus/gui/resources/";
		String ruta = "src/mus/gui/resources/";

		ArrayList<Carta> cartas = game.getJugador(0).getMano().getCartas();
		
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
		
		cartas = game.getJugador(2).getMano().getCartas();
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
		
		cartas = game.getJugador(1).getMano().getCartas();
		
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
		
		cartas = game.getJugador(3).getMano().getCartas();
		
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
		 label_eq1_jug1.setText(game.getJugador(0).getNombre());
		 label_eq2_jug1.setText(game.getJugador(1).getNombre());
		 label_eq1_jug2.setText(game.getJugador(2).getNombre());
		 label_eq2_jug2.setText(game.getJugador(3).getNombre());
	 }
	 
	 public void mostrarPuntuacion() {
		 puntuacion_eq1.setText(String.valueOf(game.getPuntuacionEquipo1()));
		 puntuacion_eq2.setText(String.valueOf(game.getPuntuacionEquipo2()));
	 }
	

    @FXML
    private void opcionesButtonClicked() {
    	try {
            // Cargar la segunda escena desde el archivo FXML
            // Parent root = FXMLLoader.load(new File("C:/Users/dalon/Desktop/UCM/2º/GPS/MUS_ElArmaSecreta/compartido/project-mus_gp-elarmasecreta/src/mus/gui/escenas/equipos.fxml").toURI().toURL());
            Parent root = FXMLLoader.load(new File("src/mus/gui/escenas/opciones.fxml").toURI().toURL());

            // Crear una nueva escena con la segunda escena
            Scene newScene = new Scene(root);

            // Obtener el Stage actual
            Stage stage = (Stage) btnOpciones.getScene().getWindow();

            // Establecer la nueva escena en el Stage
            stage.setScene(newScene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	private void after_mus() throws RemoveCartaManoException, RepartirCartaException {
		boolean seleccionadoC1 = c1.isSelected();
        if(seleccionadoC1) {
        	game.getJugador(pos_actual).getMano().remove(game.getJugador(pos_actual).getMano().getCarta(0));
        	game.repartirCarta(game.getJugador(pos_actual));     	
        }
        boolean seleccionadoC2 = c2.isSelected();
        if(seleccionadoC2) {
        	game.getJugador(pos_actual).getMano().remove(game.getJugador(pos_actual).getMano().getCarta(1));
        	game.repartirCarta(game.getJugador(pos_actual));
        }
        boolean seleccionadoC3 = c3.isSelected();
        if(seleccionadoC3) {
        	game.getJugador(pos_actual).getMano().remove(game.getJugador(pos_actual).getMano().getCarta(2));
        	game.repartirCarta(game.getJugador(pos_actual));
        }
        boolean seleccionadoC4 = c4.isSelected();
        if(seleccionadoC4) {
        	game.getJugador(pos_actual).getMano().remove(game.getJugador(pos_actual).getMano().getCarta(3));
        	game.repartirCarta(game.getJugador(pos_actual));
        }
        mostrarCartas();
        c1.setSelected(false);
		c2.setSelected(false);
		c3.setSelected(false);
		c4.setSelected(false);
        c1.setVisible(false);
		c2.setVisible(false);
		c3.setVisible(false);
		c4.setVisible(false);
		btn_listo.setVisible(false);
		label_mus.setVisible(true);
		btn_mus.setVisible(true);
		btn_cortar.setVisible(true);
	}
	
	private void mostrarPares(int pos) {
		//pos = Math.abs(mano_anterior - pos);// corregir esto para que cuando mano_anterior sea 1 y pos sea 0 pos=3
		if(pos == 0)
			label_sin_pares_11.setVisible(true);			
		else if(pos == 1)			
			label_sin_pares_21.setVisible(true);
		else if(pos == 2)			
			label_sin_pares_12.setVisible(true);
		else
			label_sin_pares_22.setVisible(true);
		
	}
	
	private void mostrarJuego(int pos) {
		label_sin_pares_11.setVisible(false);						
		label_sin_pares_22.setVisible(false);		
		label_sin_pares_12.setVisible(false);
		label_sin_pares_21.setVisible(false);
		if(pos == 0)
			label_sin_juego_11.setVisible(true);
		else if(pos == 1)
			label_sin_juego_21.setVisible(true);
		else if(pos == 2)
			label_sin_juego_12.setVisible(true);			
		else			
			label_sin_juego_22.setVisible(true);
		
	}
	
	private boolean noPares() throws OrdagoException{
		if(cont_ronda < rondas.length) {
			if(rondas[cont_ronda] == "P" && !paresComprobado) {
				paresComprobado = true;
				if (ronda_pares.seJuega()) {
					siguienteJugadorConPares(mano_anterior);
					mostrarLabelMus(pos_actual);
					return false;
				}
				else {
					panel_mus.setVisible(false);
					for(int i = 0;i < game.NUM_JUGADORES;i++) {
						if(!game.getJugador(i).tienePares()){
					        mostrarPares(i);  
					    }
					}
					
					// Crea una Timeline con un KeyFrame que espera 5 segundos
					Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), event -> {
					    // Despu�s de 5 segundos, ejecuta aumentar_ronda()
						aumentar_ronda();
					    panel_mus.setVisible(true);
					    tenerJuego();
					}));
	
					// Ejecuta la Timeline
					timeline.play();
					return true;
			   }
					
			}
			return false;
		}
		return false;
	}
	private void tenerJuego() {
		if(cont_ronda < rondas.length) {
			if(rondas[cont_ronda] == "J" && !juegoComprobado) {
				juegoComprobado = true;
				if (ronda_juego.seJuega()) {
					siguienteJugadorConJuego(mano_anterior);
					mostrarLabelMus(pos_actual);
				}
				else {
			        panel_mus.setVisible(false);
					for (int i = 0; i < game.NUM_JUGADORES; i++) {
					    if (!game.getJugador(i).tieneJuego()) {
					        mostrarJuego(i);
					    }
					}
	
					Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), event -> {
					    // Despu�s de 5 segundos, ejecuta aumentar_ronda()
						seJuegaPunto = ronda_juego.getSeJuegaPunto();
						aumentar_ronda();
					    panel_mus.setVisible(true);
					    label_sin_juego_11.setVisible(false);						
						label_sin_juego_21.setVisible(false);		
						label_sin_juego_12.setVisible(false);
						label_sin_juego_22.setVisible(false);
					    
					    
					}));
	
					// Ejecuta la Timeline
					timeline.play();
				}
			}
		}
	}
	private void aumentar_ronda() {
		System.out.println(seJuegaPunto);
		if(rondas[cont_ronda] == "J" && !seJuegaPunto)
			cont_ronda += 2;
		else
			cont_ronda++;
		pos_actual = mano_anterior;
		if(cont_ronda == rondas.length) {
			String g = label_grande.getText();
			String c = label_chica.getText();
			String p = label_pares.getText();
			String jp = label_juego_punto.getText();
			pos_actual = nueva_mano;
        	mano_anterior = nueva_mano;
        	if(nueva_mano == Game.NUM_JUGADORES) {
        		nueva_mano = 0;
        		pos_actual = nueva_mano;
        		mano_anterior = nueva_mano;
        	}
        	
        	nueva_mano++;
        	System.out.println(pos_actual + " Pos_actual" + mano_anterior + " mano_anterior" + nueva_mano + " nueva_mano");
			cont_ronda = 0;
			numero_envite.setVisible(false);
			actualizarPuntuaciones(g, c, p, jp);
			Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), event -> {
				label_grande.setText(g);
				label_chica.setText(c);
				label_pares.setText(p);
				label_juego_punto.setText(jp);
				label_grande.setVisible(false);
				label_chica.setVisible(false);
				label_pares.setVisible(false);
				label_juego_punto.setVisible(false);
				label_punuacion_ronda.setVisible(false);
				cuadro_puntuaciones.setVisible(false);
				game.repartir();
				mostrarCartas();
				btn_cortar.setVisible(true);
				btn_mus.setVisible(true);
				btn_listo.setVisible(false);
				btn_envidar.setVisible(false);
				btn_envidar_mas.setVisible(false);
				btn_pasar.setVisible(false);
				btn_ver.setVisible(false);
				label_sin_pares_11.setVisible(false);						
				label_sin_pares_22.setVisible(false);		
				label_sin_pares_12.setVisible(false);
				label_sin_pares_21.setVisible(false);
				label_sin_juego_11.setVisible(false);						
				label_sin_juego_21.setVisible(false);		
				label_sin_juego_12.setVisible(false);
				label_sin_juego_22.setVisible(false);
				mostrarLabelMus(pos_actual);
				label_ronda.setText(rondas[cont_ronda]);
				if(game.hayGanador()) {
					fin();
				}
			    
			}));

			// Ejecuta la Timeline
			timeline.play();
        	
		}
		else {
			if(game.hayGanador()) {
				fin();
			}
			mostrarLabelMus(pos_actual);
			label_ronda.setText(rondas[cont_ronda]);
		}
		
		
	}
	
	private void siguienteJugadorConPares(int pos) {
		int aux = pos;
		int cont = 0;
		if(pos == game.NUM_JUGADORES) {
			pos = 0;
			pos_actual = 0;
		}
		
		for(int i = pos;cont < game.NUM_JUGADORES ;cont++) {
			if(i == game.NUM_JUGADORES)
				i = 0;
			if (i == 1) i = 3;  
	        else if (i == 3)  i = 1;
			Jugador j = game.getJugador(i);
			System.out.println(j);
			if (i == 1) i = 3;  
	        else if (i == 3)  i = 1;
			if(!j.tienePares()) {
				mostrarPares(i);
				if (i == aux) {
					aux++;
					System.out.println(pos_actual);
					pos_actual++;
					if(pos_actual == game.NUM_JUGADORES)
						pos_actual = 0;
				}				
			}			
			i++;
		}	
		System.out.println(pos_actual);
	}
	
	private void siguienteJugadorConJuego(int pos) {
		int aux = pos;
		int cont = 0;
		if(pos == game.NUM_JUGADORES) {
			pos = 0;
			pos_actual = 0;
		}
		
		for(int i = pos;cont < game.NUM_JUGADORES ;cont++) {
			if(i == game.NUM_JUGADORES)
				i = 0;
			if (i == 1) i = 3;  
	        else if (i == 3)  i = 1;
			Jugador j = game.getJugador(i);
			System.out.println(j);
			if (i == 1) i = 3;  
	        else if (i == 3)  i = 1;
			if(!j.tieneJuego()) {
				mostrarJuego(i);
				if (i == aux) {
					aux++;
					System.out.println(pos_actual);
					pos_actual++;
					if(pos_actual == game.NUM_JUGADORES)
						pos_actual = 0;
				}				
			}			
			i++;
		}	
		System.out.println(pos_actual);
	}
	
	void jugarPares() throws OrdagoException {
		if(rondas[cont_ronda] == "P" && paresComprobado) {
			System.out.println("Dentro");
			if(ultimoBotonClickeado == btn_envidar) 
				ronda_pares.envidar(game.getJugador(pos_actual), ENVITE_POR_DEFECTO);
			else if(ultimoBotonClickeado == btn_ver)
				ronda_pares.ver(game.getJugador(pos_actual));
			else if (ultimoBotonClickeado == btn_envidar_mas){
				int e;
				try {
			        e = Integer.parseInt(numero_envite.getText());
			    } catch (NumberFormatException ex) {
			        e = 2;
			    }
				ronda_pares.subir(game.getJugador(pos_actual), e);
			}
			else if(ultimoBotonClickeado == btn_pasar && penultimoBotonClickeado == btn_pasar) {
				if(ronda_pares.getRobada())
					ronda_pares.addPuntosRobados();
				
			}
			mostrarPuntuacion();
		}
	}
	void jugarJuego() throws OrdagoException {
		if(rondas[cont_ronda] == "J" && juegoComprobado) {
			System.out.println(pos_actual);
			if(ultimoBotonClickeado == btn_envidar) 
				ronda_juego.envidar(game.getJugador(pos_actual), ENVITE_POR_DEFECTO);
			else if(ultimoBotonClickeado == btn_ver)
				ronda_juego.ver(game.getJugador(pos_actual));
			else if (ultimoBotonClickeado == btn_envidar_mas){
				int e;
				try {
			        e = Integer.parseInt(numero_envite.getText());
			    } catch (NumberFormatException ex) {
			        e = 2;
			    }
				ronda_juego.subir(game.getJugador(pos_actual), e);
			}
			else if(ultimoBotonClickeado == btn_pasar && penultimoBotonClickeado == btn_pasar) {
				if(ronda_juego.getRobada())
					ronda_juego.addPuntosRobados();
				
			}
			mostrarPuntuacion();
		}
	}
	void jugarGrande() throws OrdagoException {
		if(rondas[cont_ronda] == "G") {
			System.out.println(pos_actual);
			if(ultimoBotonClickeado == btn_envidar) 
				ronda_grande.envidar(game.getJugador(pos_actual), ENVITE_POR_DEFECTO);
			else if(ultimoBotonClickeado == btn_ver)
				ronda_grande.ver(game.getJugador(pos_actual));
			else if (ultimoBotonClickeado == btn_envidar_mas) {
				int e;
				try {
			        e = Integer.parseInt(numero_envite.getText());
			    } catch (NumberFormatException ex) {
			        e = 2;
			    }
				ronda_grande.subir(game.getJugador(pos_actual), e);
			}
			else if(ultimoBotonClickeado == btn_pasar && penultimoBotonClickeado == btn_pasar) {
				if(ronda_grande.getRobada())
					ronda_grande.addPuntosRobados();
				
			}
			mostrarPuntuacion();

		}
	}
	void jugarChica() throws OrdagoException {
		if(rondas[cont_ronda] == "C") {
			System.out.println("Dentro");
			if(ultimoBotonClickeado == btn_envidar) 
				ronda_chica.envidar(game.getJugador(pos_actual), ENVITE_POR_DEFECTO);
			else if(ultimoBotonClickeado == btn_ver)
				ronda_chica.ver(game.getJugador(pos_actual));
			else if (ultimoBotonClickeado == btn_envidar_mas){
				int e;
				try {
			        e = Integer.parseInt(numero_envite.getText());
			    } catch (NumberFormatException ex) {
			        e = 2;
			    }
				ronda_chica.subir(game.getJugador(pos_actual), e);
			}
			else if(ultimoBotonClickeado == btn_pasar && penultimoBotonClickeado == btn_pasar) {
				if(ronda_chica.getRobada())
					ronda_chica.addPuntosRobados();
				
			}
			mostrarPuntuacion();
				
		}
	}
	void jugarPunto() throws OrdagoException {
		if(rondas[cont_ronda] == "PT") {
			System.out.println("Dentro");
			if(ultimoBotonClickeado == btn_envidar) 
				ronda_punto.envidar(game.getJugador(pos_actual), ENVITE_POR_DEFECTO);
			else if(ultimoBotonClickeado == btn_ver)
				ronda_punto.ver(game.getJugador(pos_actual));
			else if (ultimoBotonClickeado == btn_envidar_mas){
				int e;
				try {
			        e = Integer.parseInt(numero_envite.getText());
			    } catch (NumberFormatException ex) {
			        e = 2;
			    }
				ronda_punto.subir(game.getJugador(pos_actual), e);
			}
			else if(ultimoBotonClickeado == btn_pasar && penultimoBotonClickeado == btn_pasar) {
				if(ronda_punto.getRobada())
					ronda_punto.addPuntosRobados();
				
			}
			mostrarPuntuacion();
		}
	}
	void jugarRonda() throws OrdagoException {
		jugarGrande();
		jugarChica();
		jugarPares();
		jugarJuego();
		jugarPunto();
	}
	
	void actualizarPuntuaciones(String grande, String chica, String pares, String juego_punto) {
		label_grande.setVisible(true);
		label_chica.setVisible(true);
		label_pares.setVisible(true);
		label_juego_punto.setVisible(true);
		label_punuacion_ronda.setVisible(true);
		cuadro_puntuaciones.setVisible(true);
		int p1_inicial = game.getPuntuacionEquipo1();
		int p2_inicial = game.getPuntuacionEquipo2();
		ronda_grande.addPuntosJugados();
		label_grande.setText(puntosRonda(p1_inicial,p2_inicial, grande));
		p1_inicial = game.getPuntuacionEquipo1();
		p2_inicial = game.getPuntuacionEquipo2();
		ronda_chica.addPuntosJugados();	
		label_chica.setText(puntosRonda(p1_inicial,p2_inicial, chica));
		p1_inicial = game.getPuntuacionEquipo1();
		p2_inicial = game.getPuntuacionEquipo2();
		ronda_pares.addPuntosJugados();
		label_pares.setText(puntosRonda(p1_inicial,p2_inicial, pares));
		p1_inicial = game.getPuntuacionEquipo1();
		p2_inicial = game.getPuntuacionEquipo2();
		ronda_juego.addPuntosJugados();
		if(seJuegaPunto)
			ronda_punto.addPuntosJugados();
		label_juego_punto.setText(puntosRonda(p1_inicial,p2_inicial, juego_punto));
		mostrarPuntuacion();
		
		
	}
	private String puntosRonda(int p1_inicial, int p2_inicial, String l) {
        int puntosRonda1 = game.getPuntuacionEquipo1() - p1_inicial;
        int puntosRonda2 = game.getPuntuacionEquipo2() - p2_inicial;

        // Concatenar los valores enteros al texto actual.
        String nuevoTexto = l + " " + puntosRonda1 + " " + puntosRonda2;

        // Establecer el nuevo texto en el Label.
        return nuevoTexto;
    }
	private void fin() {
		try {
            // Cargar la segunda escena desde el archivo FXML
            // Parent root = FXMLLoader.load(new File("C:/Users/dalon/Desktop/UCM/2º/GPS/MUS_ElArmaSecreta/compartido/project-mus_gp-elarmasecreta/src/mus/gui/escenas/equipos.fxml").toURI().toURL());
            Parent root = FXMLLoader.load(new File("src/mus/gui/escenas/final.fxml").toURI().toURL());

            // Crear una nueva escena con la segunda escena
            Scene newScene = new Scene(root);

            // Obtener el Stage actual
            Stage stage = (Stage) btn_cortar.getScene().getWindow();

            // Establecer la nueva escena en el Stage
            stage.setScene(newScene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
}
