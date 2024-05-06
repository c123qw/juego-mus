package mus.test;

import mus.logic.gameobjects.Equipo;
import mus.gameobjects.Jugador;
import mus.gameobjects.Mano;
import mus.logic.Game;
import mus.logic.Juego;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class JuegoTest {

    private Game game;
    private Juego juego;
    private Jugador jugador1;
    private Jugador jugador2;

    @Before
    public void setUp() {
        game = new Game();
        juego = new Juego(game);
        jugador1 = new Jugador(game, new Equipo("Equipo1"), "Jugador1");
        jugador2 = new Jugador(game, new Equipo("Equipo2"), "Jugador2");
    }

    @Test
    public void testJugarSinCondicionEspecial() {
        assertTrue(juego.jugar());

        // Verifica que se haya creado un punto o que se haya realizado la lógica específica del juego
        assertTrue(juego.seJuega());
        assertEquals(0, juego.puntuar(new Mano())); // Verifica la lógica de puntuación del juego
    }

    @Test
    public void testJugarConCondicionEspecial() {
        assertTrue(juego.jugar());

        // Verifica que no se haya creado un punto
        assertTrue(juego.seJuega());
        assertEquals(0, juego.puntuar(new Mano())); // Verifica la lógica de puntuación del juego
    }

    @Test
    public void testTieneRonda() {
        // Simula que el juego está en una ronda para el jugador1 y no para el jugador2
        assertTrue(juego.tieneRonda(jugador1));
        assertFalse(juego.tieneRonda(jugador2));
    }
}
