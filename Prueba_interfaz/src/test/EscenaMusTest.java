package mus.test;

import javafx.fxml.FXMLLoader;

import javafx.scene.Parent;

import javafx.scene.Scene;

import javafx.stage.Stage;

import org.junit.jupiter.api.AfterEach;

import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import org.testfx.framework.junit5.ApplicationTest;

import static org.testfx.api.FxAssert.verifyThat;

import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class EscenaMusTest {

    @Override
    public void start(Stage stage) throws Exception {
    	
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/path/to/ControladorMus.fxml"));
        
        Parent root = loader.load();
        
        Scene scene = new Scene(root);
        
        stage.setScene(scene);
        
        stage.show();
    }

    @Test
    void testImageViewsAreVisible() {
    	
        // Verificar que las ImageViews están visibles
    	
        verifyThat("#eq1_jug1_carta1", isVisible());
        
        verifyThat("#eq1_jug1_carta2", isVisible());
        
        verifyThat("#eq1_jug1_carta3", isVisible());
        
        verifyThat("#eq1_jug1_carta4", isVisible());
        
        // Verificar otras ImageViews...
        
    }

    @Test
    void testLabelsAreVisible() {
    	
        // Verificar que las Labels están visibles
    	
        verifyThat("#label_eq1_jug2", isVisible());
        
        verifyThat("#label_eq2_jug2", isVisible());
        
        verifyThat("#label_eq2_jug1", isVisible());
        
        verifyThat("#label_eq1_jug1", isVisible());
        
        // Verificar otras Labels...
        
    }

    @Test
    void testCheckBoxesAreVisible() {
    	
        // Verificar que los CheckBoxes están visibles
    	
        verifyThat("#c1", isVisible());
        
        verifyThat("#c2", isVisible());
        
        verifyThat("#c3", isVisible());
        
        verifyThat("#c4", isVisible());
        
    }

}
