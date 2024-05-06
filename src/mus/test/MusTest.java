package mus.test;

import mus.logic.gameobjects.*;
import mus.logic.Game;
import mus.logic.Mus;


import org.junit.Test;
import static org.junit.Assert.*;

public class MusTest {

    @Test
    public void testJugarMusCompleto() {
        Game game = new Game();
        Mus mus = new Mus(game);

        // Configurar las manos, la baraja, etc.
        game.repartir(); 

        // Ejecutar el método jugar de la clase Mus
        assertTrue(mus.jugar());

        // Verificar el estado después de un Mus
        for (Jugador jugador : game.getJugadores()) {
            assertFalse(jugador.getMano().tieneJuego());
        }
    }

    @Test
    public void testPuntuacionMus() {
        // Crear una instancia de Mus y Game
        Game game = new Game();
        Mus mus = new Mus(game);

        // Crear jugadores y asignarlos al juego
        Jugador jugador1 = new Jugador(game, new Equipo("Equipo1"), "Jugador1");
        Jugador jugador2 = new Jugador(game, new Equipo("Equipo2"), "Jugador2");
        Jugador jugador3 = new Jugador(game, new Equipo("Equipo1"), "Jugador3");
        Jugador jugador4 = new Jugador(game, new Equipo("Equipo2"), "Jugador4");

        // Configurar las manos, la baraja, etc.
        game.repartir(); 

        // Ejecutar el método jugar de la clase Mus
        assertTrue(mus.jugar());

        // Verificar que la puntuación se ha sumado correctamente
        assertEquals(1, jugador1.getEquipo().getPuntuacion());
        assertEquals(1, jugador3.getEquipo().getPuntuacion());
    }
}
