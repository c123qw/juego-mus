import javafx.fxml.FXMLLoader;

import javafx.scene.Parent;

import javafx.scene.Scene;

import javafx.stage.Stage;

import org.junit.Test;

import org.testfx.framework.junit.ApplicationTest;

import static org.testfx.api.FxAssert.verifyThat;

import static org.testfx.matcher.base.NodeMatchers.*;

public class TestControladorInicio extends ApplicationTest {

    @Override
    public void start(Stage stage) throws Exception {
    	
        Parent root = FXMLLoader.load(getClass().getResource("/ruta/a/TuArchivoFXML.fxml")); // Reemplaza "/ruta/a/TuArchivoFXML.fxml" con la ruta real de tu archivo FXML
        
        stage.setScene(new Scene(root));
        
        stage.show();
        
    }

    @Test
    public void testLabels() {
    	
        // Verifica que los labels contengan el texto esperado
    	
        verifyThat(".label", hasText("MUS"));
        
        verifyThat(".label", hasText("El Arma Secreta"));
        
    }

    @Test
    public void testBotonJugar() {
    	
        // Verifica el botón "¡JUGAR!" 
    	
        verifyThat(".button", hasText("¡JUGAR!"));
        
        // Haz clic en el botón "¡JUGAR!"
        
        clickOn(".button");
        
    }

    @Test
    public void testBotonReglas() {
    	
        // Verifica que el botón "Reglas del Juego" esté presente
    	
        verifyThat(".button", hasText("Reglas del Juego"));
        
        // Haz clic en el botón "Reglas del Juego"
        
        clickOn(".button");
        
    }

    @Test
    public void testBackgroundImage() {
    	
        // Verifica que la imagen de fondo esté presente
    	
        verifyThat(".image-view", isVisible())
        
    }

    @Test
    public void testBackgroundImageFit() {
    	
        // Verifica que la imagen de fondo se ajuste correctamente
    	
        ImageView imageView = lookup(".image-view").query();
        
        assertEquals(imageView.getFitHeight(), 387.0);
        
        assertEquals(imageView.getFitWidth(), 626.0);
        
    }

    @Test
    public void testBotonAtrasVisible() {
    	
        // Verifica que el botón "Atrás" esté presente y sea visible
    	
        verifyThat(".button", hasText("Atrás"));
        
        verifyThat(".button", isVisible());
        
    }

    
}
