package mus.test;

import javafx.fxml.FXMLLoader;

import javafx.scene.Parent;

import javafx.scene.Scene;

import javafx.scene.image.ImageView;

import javafx.stage.Stage;

import org.junit.Test;

import org.testfx.framework.junit.ApplicationTest;

import static org.testfx.api.FxAssert.verifyThat;

import static org.testfx.matcher.base.NodeMatchers.*;

public class EscenaMesaTest {

    @Override
    public void start(Stage stage) throws Exception {
    	
        Parent root = FXMLLoader.load(getClass().getResource("/ruta/a/TuArchivoFXML.fxml")); // Reemplaza "/ruta/a/TuArchivoFXML.fxml" con la ruta real de tu archivo FXML
        
        stage.setScene(new Scene(root));
        
        stage.show();
        
    }

    @Test
    public void testBotonAtras() {
    	
        verifyThat("#btnAtras", hasText("Atrás"));
        
        clickOn("#btnAtras");
        
    }

    @Test
    public void testImageViews() {
    	
        // Verifica que las ImageView estén presentes
    	
        verifyThat("#eq1_jug1_carta1", isVisible());
        
        verifyThat("#eq1_jug1_carta2", isVisible());
        
        verifyThat("#eq1_jug1_carta3", isVisible());
        
        verifyThat("#eq1_jug1_carta4", isVisible());
        
        verifyThat("#eq2_jug1_carta1", isVisible());
        
        verifyThat("#eq2_jug1_carta2", isVisible());
        
        verifyThat("#eq2_jug1_carta3", isVisible());
        
        verifyThat("#eq2_jug1_carta4", isVisible());
        
        verifyThat("#eq1_jug2_carta1", isVisible());
        
        verifyThat("#eq1_jug2_carta2", isVisible());
        
        verifyThat("#eq1_jug2_carta3", isVisible());
        
        verifyThat("#eq1_jug2_carta4", isVisible());
        
        verifyThat("#eq2_jug2_carta1", isVisible());
        
        verifyThat("#eq2_jug2_carta2", isVisible());
        
        verifyThat("#eq2_jug2_carta3", isVisible());
        
        verifyThat("#eq2_jug2_carta4", isVisible());
        
    }

    @Test
    public void testLabels() {
    	
        // Verifica que los labels estén presentes y tengan el texto esperado
    	
        verifyThat("#label_eq1_jug1", hasText("Label"));
        
        verifyThat("#label_eq1_jug2", hasText("Label"));
        
        verifyThat("#label_eq2_jug1", hasText("Label"));
        
        verifyThat("#label_eq2_jug2", hasText("Label"));
        
        verifyThat("#puntuacion_eq1", hasText("Label"));
        
        verifyThat("#puntuacion_eq2", hasText("Label"));
        
        verifyThat("#label_ronda", hasText("M"));
        
        verifyThat("#label_sin_pares_11", hasText("Sin pares"));
        
        verifyThat("#label_sin_pares_12", hasText("Sin pares"));
        
        verifyThat("#label_sin_pares_21", hasText("Sin pares"));
        
        verifyThat("#label_sin_pares_22", hasText("Sin pares"));
        
        verifyThat("#label_sin_juego_11", hasText("Sin juego"));
        
        verifyThat("#label_sin_juego_12", hasText("Sin juego"));
        
        verifyThat("#label_sin_juego_21", hasText("Sin juego"));
        
        verifyThat("#label_sin_juego_22", hasText("Sin juego"));
        
    }

    @Test
    public void testButtonEmpezar() {
    	
        verifyThat("#btn_empezar", hasText("¡EMPEZAR!"));
        
        clickOn("#btn_empezar");
        
    }

    @Test
    public void testCheckBoxes() {
    	
        // Verifica que los CheckBoxes estén presentes
    	
        verifyThat("#c1", isVisible());
        
        verifyThat("#c2", isVisible());
        
        verifyThat("#c3", isVisible());
        
        verifyThat("#c4", isVisible());

    }

    @Test
    public void testPanelMus() {
    	
        // Verifica que el panel MUS esté presente
    	
        verifyThat("#panel_mus", isVisible());
        
    }

}

