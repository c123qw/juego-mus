package mus.control.commands;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import mus.logic.gameobjects.Jugador;
import mus.logic.GameControl;
import mus.logic.Ronda;

public abstract class ParamsCommand extends Command{
	protected int por_defecto;
	protected TextField envite;
	
	public ParamsCommand(int por_defecto) {
		this.por_defecto = por_defecto;
	}

	@Override
	public Node parse(Parent root, VBox vbox, Command c, GameControl game, Ronda ronda, Jugador jugador) {
		VBox envidarCommand = new VBox();
		envidarCommand.setSpacing(20);
		Button button = new Button(c.getName());
		envidarCommand.getChildren().add(button);
        button.setOnAction(event -> {
            c.execute(game, ronda, jugador);
            ((AnchorPane)root).getChildren().remove(vbox);
        });
        envite = new TextField();
        envite.setPromptText(String.valueOf(por_defecto));
        envite.setPrefWidth(30);
        envidarCommand.getChildren().add(envite );
        envite .setTextFormatter(new TextFormatter<>(change -> {
            if (change.getControlNewText().matches("\\d*")) {
                return change;
            }
            return null;
        }));
        return envidarCommand;
	}
}
