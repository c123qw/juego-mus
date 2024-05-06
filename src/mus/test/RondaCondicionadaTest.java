package mus.test;

import mus.logic.Game;
import mus.logic.RondaCondicionada;
import mus.logic.gameobjects.Jugador;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class RondaCondicionadaTest {

    private Game game;
    private RondaCondicionada rondaCondicionada;

    @Before
    public void setUp() {
        game = new Game();
        rondaCondicionada = new RondaCondicionada(game, "TestRondaCondicionada");
    }

    @Test
    public void testSeJuegaAmbosEquipos() {
        // Configurar el estado del juego y repartir las cartas
        game.repartir();

        // Configurar la ronda para que todos los jugadores tengan la ronda
        for (int i = 0; i < Game.NUM_JUGADORES; i++) {
            Jugador jugador = game.getJugadorAt(i);
            assertTrue(rondaCondicionada.tieneRonda(jugador));
        }

        // Verificar que la ronda se juega porque todos los jugadores tienen la ronda
        assertTrue(rondaCondicionada.seJuega());
    }

    @Test
    public void testNoSeJuegaUnEquipo() {
        // Configurar el estado del juego y repartir las cartas
        game.repartir();

        // Configurar la ronda para que solo algunos jugadores tengan la ronda
        for (int i = 0; i < Game.NUM_JUGADORES; i++) {
            Jugador jugador = game.getJugadorAt(i);
            if (i % 2 == 0) {
                // Hacer que los jugadores pares no tengan la ronda
                assertFalse(rondaCondicionada.tieneRonda(jugador));
            } else {
                assertTrue(rondaCondicionada.tieneRonda(jugador));
            }
        }

        // Verificar que la ronda no se juega porque un equipo no tiene la ronda
        assertFalse(rondaCondicionada.seJuega());
    }

    @Test
    public void testJugarConRondaCondicionada() {
        // Configurar el estado del juego y repartir las cartas
        game.repartir();

        // Verificar que la ronda condicionada se juega correctamente
        assertTrue(rondaCondicionada.jugar());
    }
}
