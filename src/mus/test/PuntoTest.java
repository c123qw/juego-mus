package mus.test;

import static org.junit.Assert.assertEquals;

import mus.logic.gameobjects.Carta;
import mus.logic.gameobjects.Jugador;
import mus.logic.gameobjects.Mano;
import mus.logic.Game;
import mus.logic.Punto;
import org.junit.Before;
import org.junit.Test;

public class PuntoTest {

    private Game game;
    private Punto punto;

    @Before
    public void setUp() {
        game = new Game();
        punto = new Punto(game);
    }

    @Test
    public void testPuntuarPunto() {
        // Configurar el estado del juego y repartir las cartas
        game.repartir();

        // Obtener la mano de un jugador para puntuar puntos
        Jugador jugadorConPunto = game.getJugadorAt(0);
        Mano manoConPunto = jugadorConPunto.getMano();

        // Configurar la mano para puntuar puntos
        manoConPunto.add(new Carta("OROS", 7));
        manoConPunto.add(new Carta("BASTOS", 5));
        manoConPunto.add(new Carta("ESPADAS", 3));
        manoConPunto.add(new Carta("COPAS", 2));

        // Verificar que la puntuación sea la esperada
        assertEquals(17, punto.puntuar(manoConPunto));
    }

    @Test
    public void testPuntuarPuntoSinCartas() {
        // Configurar el estado del juego y repartir las cartas
        game.repartir();

        // Obtener la mano de un jugador sin cartas
        Jugador jugadorSinCartas = game.getJugadorAt(1);
        Mano manoSinCartas = jugadorSinCartas.getMano();

        // Verificar que la puntuación sea 0 sin cartas
        assertEquals(0, punto.puntuar(manoSinCartas));
    }
}