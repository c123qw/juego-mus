package mus.control.commands;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import mus.logic.GameControl;
import mus.logic.Ronda;
import mus.logic.gameobjects.Jugador;

public abstract class NoParamsCommand extends Command {
	@Override
	public Button parse(Parent root, VBox vbox, Command c, GameControl game, Ronda ronda, Jugador jugador) {
		Button button = new Button(c.getName());
        button.setOnAction(event -> {
            c.execute(game, ronda, jugador);
            ((AnchorPane)root).getChildren().remove(vbox);
        });
        return button;
	}
}