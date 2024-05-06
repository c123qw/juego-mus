package mus.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import mus.logic.Game;
import mus.logic.Pares;
import mus.logic.gameobjects.Jugador;
import mus.logic.gameobjects.Mano;

import org.junit.Before;
import org.junit.Test;

public class ParesTest {

    private Game game;
    private Pares pares;

    @Before
    public void setUp() {
        game = new Game();
        pares = new Pares(game);
    }

    @Test
    public void testPuntuarPares() {
        // Configurar el estado del juego y repartir las cartas
        game.repartir();

        // Obtener la mano de un jugador con pares
        Jugador jugadorConPares = game.getJugadorAt(0);
        Mano manoConPares = jugadorConPares.getMano();

        // Verificar que la puntuación sea la esperada
        assertEquals(2, pares.puntuar(manoConPares));
    }

    @Test
    public void testTieneRondaConPares() {
        // Configurar el estado del juego y repartir las cartas
        game.repartir();

        // Obtener la mano de un jugador con pares
        Jugador jugadorConPares = game.getJugadorAt(0);

        // Verificar que tiene la ronda con pares
        assertTrue(pares.tieneRonda(jugadorConPares));
    }

    @Test
    public void testNoTieneRondaSinPares() {
        // Configurar el estado del juego y repartir las cartas
        game.repartir();

        // Obtener la mano de un jugador sin pares (por ejemplo, el segundo jugador)
        Jugador jugadorSinPares = game.getJugadorAt(1);

        // Verificar que no tiene la ronda con pares
        assertFalse(pares.tieneRonda(jugadorSinPares));
    }

}
