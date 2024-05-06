package mus.test;

import javafx.fxml.FXMLLoader;

import javafx.scene.Parent;

import javafx.scene.Scene;

import javafx.stage.Stage;

import org.junit.Test;

import org.testfx.framework.junit.ApplicationTest;

import static org.testfx.api.FxAssert.verifyThat;

import static org.testfx.matcher.base.NodeMatchers.*;


public class TestControladorEquipos extends ApplicationTest {

    @Override
    public void start(Stage stage) throws Exception {
        
    	Parent root = FXMLLoader.load(getClass().getResource("/ruta/a/TuArchivoFXML.fxml")); // Reemplaza "/ruta/a/TuArchivoFXML.fxml" con la ruta real de tu archivo FXML
        
    	stage.setScene(new Scene(root));
        
        stage.show();
        
    }

    @Test
    public void testLabels() {
    	
        // Verifica que los labels contengan el texto esperado
    	
        verifyThat(".label", hasText("EQUIPO 1"));
        
        verifyThat(".label", hasText("EQUIPO 2"));
        
        verifyThat(".label", hasText("JUGADOR 1:"));
        
        verifyThat(".label", hasText("JUGADOR 2:"));
        
        // Agrega verificaciones adicionales para los otros labels si es necesario
        
    }

    @Test
    public void testBotonListoEquipos() {
    	
        // Verifica que el botón "¡LISTO!" esté presente
    	
        verifyThat(".button", hasText("¡LISTO!"));
        
        // Haz clic en el botón "¡LISTO!"
        
        clickOn(".button");
        
        // Agrega verificaciones adicionales si es necesario
        
    }

    @Test
    public void testBotonAtras() {
    	
        // Verifica que el botón "Atrás" esté presente
    	
        verifyThat(".button", hasText("Atrás"));
        
        // Haz clic en el botón "Atrás"
        
        clickOn(".button");
        
        // Agrega verificaciones adicionales si es necesario
    }
    
}
