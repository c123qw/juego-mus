package mus.test;

import mus.gameobjects.*;
import mus.logic.Chica;
import mus.logic.Game;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ChicaTest {

    private Game game;
    private Chica chica;

    @Before
    public void setUp() {
        game = new Game();
        chica = new Chica(game);
    }

    @Test
    public void testConstructor() {
        assertNotNull(chica);
        assertEquals("CHICA", chica.getNombre());
        assertFalse(chica.hayEnvite());
        assertEquals(0, chica.getApuestaAnterior());
        assertEquals(0, chica.getApuestaActual());
        assertNull(chica.getJugadorApuesta());
    }

    @Test
    public void testPuntuar() {
        Jugador jugador = new Jugador(game, new Equipo("Equipo1"), "Jugador1");
        Mano mano = new Mano();

        // Asumiendo una mano específica para puntuar
        mano.add(new Carta("OROS", 1));
        mano.add(new Carta("OROS", 2));
        mano.add(new Carta("OROS", 3));
        mano.add(new Carta("OROS", 4));

        jugador.recibirCarta(mano.getMano().get(0));
        jugador.recibirCarta(mano.getMano().get(1));
        jugador.recibirCarta(mano.getMano().get(2));
        jugador.recibirCarta(mano.getMano().get(3));

        int puntuacionEsperada = mano.puntuarChica();
        int puntuacionObtenida = chica.puntuar(jugador.getMano());

        assertEquals(puntuacionEsperada, puntuacionObtenida);
    }

    
}