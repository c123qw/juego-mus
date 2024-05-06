package mus.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import mus.logic.gameobjects.Equipo;
import mus.logic.gameobjects.Jugador;
import mus.logic.gameobjects.Mano;
import mus.logic.Game;
import mus.logic.Ronda;

import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class RondaTest {

    private Game game;
    private TestRonda testRonda;

    @Before
    public void setUp() {
        game = new Game();
        testRonda = new TestRonda(game, "TestRonda");
    }

    @Test
    public void testSeJuega() {
        assertTrue(testRonda.seJuega());
    }

    @Test
    public void testTieneRonda() {
        Jugador jugador = game.getJugadorAt(0);
        assertTrue(testRonda.tieneRonda(jugador));
    }

    @Test
    public void testPuntuar() {
        Mano mano = new Mano(); 
        assertEquals(-1, testRonda.puntuar(mano));
    }

    /**
     * Clase hija concreta para pruebas unitarias de la clase abstracta Ronda.
     * Proporciona implementaciones específicas para los métodos abstractos y protegidos de Ronda
     * que están destinados a ser probados en el contexto de las pruebas de Ronda.
     */
    private static class TestRonda extends Ronda {
        public TestRonda(Game game, String nombre) {
            super(game, nombre);
        }
    }
}
