package mus.test;

import mus.gameobjects.*;
import mus.logic.Game;
import mus.logic.Grande;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class GrandeTest {

    private Game game;
    private Grande grande;

    @Before
    public void setUp() {
        game = new Game();
        grande = new Grande(game);
    }

    @Test
    public void testConstructor() {
        assertNotNull(grande);
        assertEquals("GRANDE", grande.getNombre());
        assertFalse(grande.hayEnvite());
        assertEquals(0, grande.getApuestaAnterior());
        assertEquals(0, grande.getApuestaActual());
        assertNull(grande.getJugadorApuesta());
    }

    @Test
    public void testPuntuar() {
        Jugador jugador = new Jugador(game, new Equipo("Equipo1"), "Jugador1");
        Mano mano = new Mano();

        // Asumiendo una mano específica para puntuar
        mano.add(new Carta("OROS", 1));
        mano.add(new Carta("COPAS", 10));
        mano.add(new Carta("ESPADAS", 12));
        mano.add(new Carta("BASTOS", 7));

        jugador.recibirCarta(mano.getMano().get(0));
        jugador.recibirCarta(mano.getMano().get(1));
        jugador.recibirCarta(mano.getMano().get(2));
        jugador.recibirCarta(mano.getMano().get(3));

        int puntuacionEsperada = mano.puntuarGrande();
        int puntuacionObtenida = grande.puntuar(jugador.getMano());

        assertEquals(puntuacionEsperada, puntuacionObtenida);
    }

    @Test
    public void testPuntuarConCartasEspeciales() {
        Jugador jugador = new Jugador(game, new Equipo("Equipo1"), "Jugador1");
        Mano mano = new Mano();

        // Asumiendo una mano con cartas especiales
        mano.add(new Carta("OROS", 7));  // Siete de oros, carta especial
        mano.add(new Carta("COPAS", 10));
        mano.add(new Carta("ESPADAS", 12));
        mano.add(new Carta("BASTOS", 3));

        jugador.recibirCarta(mano.getMano().get(0));
        jugador.recibirCarta(mano.getMano().get(1));
        jugador.recibirCarta(mano.getMano().get(2));
        jugador.recibirCarta(mano.getMano().get(3));

        // Puntuación esperada: 7 (carta especial) + 10 + 12 + 3 = 32
        int puntuacionEsperada = 32;
        int puntuacionObtenida = grande.puntuar(jugador.getMano());

        assertEquals(puntuacionEsperada, puntuacionObtenida);
    }
    
}