package mus.test;

import org.junit.Before;
import org.junit.Test;
import org.testfx.framework.junit.ApplicationTest;
import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.*;

public class EscenaFinalTest {

    @Test
    public void testMensajeVictoria() {
        verifyThat(".label", hasText("¡Equipo X ha ganado la partida!"));
        verifyThat(".label", hasText("¡Felicidades!"));
    }

    @Test
    public void testBotonReiniciar() {
        verifyThat(".button", hasText("Reiniciar Juego"));
        clickOn(".button");
        // Agregar verificaciones adicionales si es necesario
    }

    @Test
    public void testBotonSalir() {
        verifyThat(".button", hasText("Salir"));
        clickOn(".button");
        // Agregar verificaciones adicionales si es necesario
    }
}
