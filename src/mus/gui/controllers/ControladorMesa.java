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
import mus.exceptions.OrdagoException;
import mus.exceptions.RepartirCartaException;
import mus.exceptions.gameObjectsExceptions.RemoveCartaManoException;
import mus.gui.Gui;
import mus.logic.Game;
import mus.logic.GameRondas;
import mus.logic.Grande;
import mus.logic.Juego;
import mus.logic.Mus;
import mus.logic.Pares;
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
	
	private boolean paresJugado;
	private boolean juegoJugado;
	
	private int mano_anterior = 0;
	private int nueva_mano = 1;
	
	private RondaDeJuego ronda;
	private RondaCondicionada ronda_condicionada;
	
	private int cont_ronda = 0;
	
	String[] rondas = {"M","G", "C", "P", "J"};
	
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
		
	}
	
	@FXML
	public void mostrarLabelMus(int jug) {
		label_mus.setText("Turno: " + game.getJugador(jug).getNombre());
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
		paresJugado = false;
		juegoJugado = false;
		btn_mus.setVisible(false);
		btn_cortar.setVisible(false);
		btn_listo.setVisible(false);
		btn_envidar.setVisible(true);
		btn_envidar_mas.setVisible(true);
		btn_pasar.setVisible(true);
		ronda = new Grande((GameRondas)	game);
		btn_ver.setVisible(false);
		mostrarLabelMus(pos_actual);
		cont_ronda++;
        label_ronda.setText(rondas[cont_ronda]);
	}
	
	@FXML
	private void btn_envidar_clicked() {
		antepenultimoBotonClickeado = penultimoBotonClickeado;
		penultimoBotonClickeado = ultimoBotonClickeado;
		ultimoBotonClickeado = btn_envidar;
		btn_envidar.setVisible(false);
		btn_ver.setVisible(true);
		if(pos_actual == mano_anterior) {
			pos_actual++;
			mostrarLabelMus(pos_actual);
		}
		
		else if(Math.abs(pos_actual - mano_anterior) == 3) {
			pos_actual = mano_anterior;
			mostrarLabelMus(pos_actual);
		}
		else{
			pos_actual--;
			mostrarLabelMus(pos_actual);
		}
		mostrarLabelMus(pos_actual);
		
		
		if(!noPares())
			tenerJuego();
	}
	
	@FXML
	private void btn_envidar_mas_clicked() {
		antepenultimoBotonClickeado = penultimoBotonClickeado;
		penultimoBotonClickeado = ultimoBotonClickeado;
		ultimoBotonClickeado = btn_envidar_mas;
		btn_envidar.setVisible(false);
		btn_envidar_mas.setVisible(false);
		btn_pasar.setVisible(false);
		btn_ver.setVisible(false);
		numero_envite.setVisible(true);
		numero_envite.setOnKeyPressed(event -> {
		    // Verifica si la tecla presionada es Enter
		    if (event.getCode() == KeyCode.ENTER) {
		        // Realiza la acci�n deseada
		    	numero_envite.setText("");
		    	numero_envite.setVisible(false);
		    	//game.envidar(ronda, game.getJugadorAt(pos_actual), Integer.parseInt(numero_envite.getText()));
		    	btn_ver.setVisible(true);
				btn_envidar_mas.setVisible(true);
				btn_pasar.setVisible(true);
				if(pos_actual == mano_anterior) {
					pos_actual++;
					mostrarLabelMus(pos_actual);
				}
				else if(Math.abs(pos_actual - mano_anterior) == 3) {
					pos_actual = mano_anterior;
					mostrarLabelMus(pos_actual);
				}
				else{
					pos_actual--;
					mostrarLabelMus(pos_actual);
				}
				
		    }
		});
		
		if(!noPares())
			tenerJuego();
		
	}
	
	@FXML
	private void btn_pasar_clicked() {
		antepenultimoBotonClickeado = penultimoBotonClickeado;
		penultimoBotonClickeado = ultimoBotonClickeado;
		ultimoBotonClickeado = btn_pasar;
		
		
		if (((ultimoBotonClickeado.getId() == btn_pasar.getId()) && (penultimoBotonClickeado.getId() == btn_envidar.getId())) || ((ultimoBotonClickeado.getId() == btn_pasar.getId()) && (penultimoBotonClickeado.getId() == btn_envidar_mas.getId()))) {
			pos_actual += 2;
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
	}
	
	@FXML
	private void btn_ver_clicked() {
		antepenultimoBotonClickeado = penultimoBotonClickeado;
		penultimoBotonClickeado = ultimoBotonClickeado;
		ultimoBotonClickeado = btn_ver;
		btn_ver.setVisible(false);
		btn_envidar.setVisible(true);
		aumentar_ronda();
        
		if(!noPares())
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
    private void atrasButtonClicked() {
    	try {
            // Cargar la segunda escena desde el archivo FXML
            // Parent root = FXMLLoader.load(new File("C:/Users/dalon/Desktop/UCM/2º/GPS/MUS_ElArmaSecreta/compartido/project-mus_gp-elarmasecreta/src/mus/gui/escenas/equipos.fxml").toURI().toURL());
            Parent root = FXMLLoader.load(new File("mus/gui/escenas/equipos.fxml").toURI().toURL());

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
		pos = Math.abs(mano_anterior - pos);// corregir esto para que cuando mano_anterior sea 1 y pos sea 0 pos=3
		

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
	
	private boolean noPares(){
		if(rondas[cont_ronda] == "P" && !paresJugado) {
			paresJugado = true;
			ronda_condicionada = new Pares((GameRondas)	game);
			if (ronda_condicionada.seJuega()) {
				siguienteJugadorConPares(0);
				return false;
			}
			else {
				for(int i = 0;i < game.NUM_JUGADORES;i++) {
					if(!game.getJugador(i).tienePares()){
				        mostrarPares(i);  
				    }
				}
				
				// Crea una Timeline con un KeyFrame que espera 5 segundos
				Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), event -> {
				    // Despu�s de 5 segundos, ejecuta aumentar_ronda()
				    aumentar_ronda();
				    tenerJuego();
				}));

				// Ejecuta la Timeline
				timeline.play();
				return true;
		   }
				
		}
		return false;
	}
	private void tenerJuego() {
		if(rondas[cont_ronda] == "J" && !juegoJugado) {
			juegoJugado = true;
			ronda_condicionada = new Juego((GameRondas)	game);
			if (ronda_condicionada.seJuega()) {
				siguienteJugadorConJuego(0);
			}
			else {
				for (int i = 0; i < game.NUM_JUGADORES; i++) {
				    if (!game.getJugador(i).tieneJuego()) {
				        mostrarJuego(i);
				    }
				}

				Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5), event -> {
				    // Despu�s de 5 segundos, ejecuta aumentar_ronda()
				    aumentar_ronda();
				    
				}));

				// Ejecuta la Timeline
				timeline.play();
			}
		}
	}
	private void aumentar_ronda() {
		cont_ronda++;
		pos_actual = mano_anterior;
		if(cont_ronda == rondas.length) {
        	pos_actual = nueva_mano;
        	mano_anterior = nueva_mano;
        	if(nueva_mano == Game.NUM_JUGADORES) {
        		nueva_mano = 0;
        		pos_actual = nueva_mano;
        	}
        	nueva_mano++;
			cont_ronda = 0;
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
		}
		mostrarLabelMus(pos_actual);
		label_ronda.setText(rondas[cont_ronda]);
		
	}
	
	private void siguienteJugadorConPares(int pos) {
		int aux = pos;
		for(int i = pos;i < game.NUM_JUGADORES;i++) {
			if(!game.getJugador(i).tienePares()) {
				mostrarPares(i);
				if (i == aux) {
					aux++;
					pos_actual++;
				}				
			}			
		}	
		System.out.println(pos_actual);
	}
	
	private void siguienteJugadorConJuego(int pos) {
		int aux = pos;
		for(int i = pos;i < game.NUM_JUGADORES;i++) {
			if(!game.getJugador(i).tieneJuego()) {
				mostrarJuego(i);
				if (i == aux) {
					aux++;
					pos_actual++;
				}
				
			}			
		}	
		System.out.println(pos_actual);
	}
}
