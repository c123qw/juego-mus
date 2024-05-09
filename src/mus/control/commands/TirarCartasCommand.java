package mus.control.commands;

import java.util.ArrayList;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import mus.logic.gameobjects.Carta;
import mus.logic.gameobjects.Jugador;
import mus.logic.gameobjects.Mano;
import mus.logic.GameControl;
import mus.logic.Ronda;

public class TirarCartasCommand extends Command{
		private int numCartas;
	private ArrayList<CheckBox> checkboxes;
	
	@Override
	public String getName() {
		return "Tirar Cartas";
	}

	@Override
	public String getShortcut() {		
		return "T";
	}

	@Override
	public Node parse(Parent root, VBox vbox, Command c, GameControl game, Ronda ronda, Jugador jugador) {
		Button button = new Button(c.getName());
        button.setOnAction(event -> {
            c.execute(game, ronda, jugador);
            ((AnchorPane)root).getChildren().remove(vbox);
        });
        HBox hboxCheckBoxes = new HBox();
        hboxCheckBoxes.setSpacing(30);
        checkboxes = new ArrayList<>();
		for(int i = 0; i < Mano.MAX_CARTAS_MANO; i++) {
			CheckBox cb = new CheckBox();
			hboxCheckBoxes .getChildren().add(cb);
			checkboxes.add(cb);
		}
		hboxCheckBoxes.setRotate(-90 * (jugador.getNumJugador() % 2 == 0 ? 0 : jugador.getNumJugador()));
		hboxCheckBoxes.setLayoutX(jugador.getNumJugador() % 2 == 0 ? 225 : jugador.getNumJugador() == 1 ? 410 : 40);
		hboxCheckBoxes.setLayoutY(jugador.getNumJugador() % 2 == 1 ? 205 : jugador.getNumJugador() == 0 ? 260 : 160);
		((AnchorPane) root).getChildren().add(hboxCheckBoxes);
        return button;
	}

	@Override
	public void execute(GameControl game, Ronda ronda, Jugador jugador){
		ArrayList<Carta> cartas = new ArrayList<>();
		for (int i = 0; i < Mano.MAX_CARTAS_MANO; i++) {
			CheckBox cb = checkboxes.get(i);
			if(cb.isSelected())
				cartas.add(jugador.getCarta(i));
			((HBox) cb.getParent()).getChildren().remove(cb);
		}
		numCartas = cartas.size();
		game.darseMus(ronda, jugador, numCartas, cartas);	
	}
}