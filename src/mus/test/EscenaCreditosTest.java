package mus.test;

import org.junit.Test;

import org.testfx.framework.junit.ApplicationTest;

import static org.testfx.api.FxAssert.verifyThat;

import static org.testfx.matcher.base.NodeMatchers.*;

public class EscenaCreditosTest {

    @Override
    public void start(Stage stage) throws Exception {
    	
        Parent root = FXMLLoader.load(getClass().getResource("/ruta/a/TuArchivoFXML.fxml")); // Reemplaza "/ruta/a/TuArchivoFXML.fxml" con la ruta real de tu archivo FXML
        stage.setScene(new Scene(root));
        stage.show();
        
    }

    @Test
    public void testLabels() {
    	
        // Verifica que los labels contengan el texto esperado
    	
        verifyThat(".label", hasText("El proyecto consistirá en el conocido y reputado juego de cartas español conocido como El Mus, el cual se juega con 4 cartas por persona y en el que se enfrentan dos parejas con el objetivo de alcanzar la cifra de 40 puntos o amarracos."));
        verifyThat(".label", hasText("La partida se divide en rondas indefinidas hasta que una de las parejas logre la puntuación previamente mencionada. Cada ronda se estructura a su vez en 4 tipos diferentes de juego, las cuales no comenzarán hasta que una pareja decida cortar mus, es decir, dejar de descartarse cartas y cambiarlas por otras del mazo."));
        
        // Agrega verificaciones adicionales para los otros labels si es necesario
    }

    @Test
    public void testBotonAtras() {
    	
        // Verifica que el botón "Atrás" esté presente
    	
        verifyThat(".button", hasText("Atrás"));
        
        // Haz clic en el botón "Atrás"
        
        clickOn(".button");
        
        // Agrega verificaciones adicionales si es necesari
    }

}
