package mus.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import mus.gameobjects.Equipo;
import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;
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
    public void testGetNombre() {
        assertEquals("TestRonda", testRonda.getNombre());
    }

    @Test
    public void testGetApuestaActual() {
        assertEquals(0, testRonda.getApuestaActual());
    }

    @Test
    public void testGetApuestaAnterior() {
        assertEquals(0, testRonda.getApuestaAnterior());
    }

    @Test
    public void testGetJugadorApuesta() {
        assertEquals(null, testRonda.getJugadorApuesta());
    }

    @Test
    public void testHayEnvite() {
        assertFalse(testRonda.hayEnvite());
    }

    @Test
    public void testIgualadas() {
        assertFalse(testRonda.igualadas());
    }

    @Test
    public void testRobada() {
        assertFalse(testRonda.robada());
    }

    @Test
    public void testGetMano() {
        assertEquals(0, testRonda.getMano());
    }

    @Test
    public void testGetJugadorAt() {
        Jugador jugador = testRonda.getJugadorAt(0);
        assertEquals("Jugador1", jugador.getNombre());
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

        @Override
        protected boolean seJuega() {
            return true;
        }

        @Override
        protected boolean tieneRonda(Jugador jugador) {
            return true;
        }

        @Override
        protected int puntuar(Mano mano) {
            return -1;
        }
    }
}
