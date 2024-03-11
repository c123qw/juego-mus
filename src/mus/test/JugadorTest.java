package mus.test;

import mus.gameobjects.*;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class JugadorTest {

    private Jugador jugador;
    private Equipo equipo;

    @Before
    public void setUp() {
        equipo = new Equipo("Los Ganadores");
        jugador = new Jugador(null, equipo, "Juan");
    }

    @Test
    public void testGetNombre() {
        assertEquals("Juan", jugador.getNombre());
    }

    @Test
    public void testGetEquipo() {
        assertEquals(equipo, jugador.getEquipo());
    }

    @Test
    public void testEsParejaDe() {
        Jugador otroJugador = new Jugador(null, equipo, "Pedro");
        assertTrue(jugador.esParejaDe(otroJugador));
    }

    @Test
    public void testGetMano() {
        assertNotNull(jugador.getMano());
    }

    @Test
    public void testRecibirCarta() {
        Carta carta = new Carta("OROS", 7);
        jugador.recibirCarta(carta);
        assertEquals(1, jugador.getNumCartas());
    }

    @Test
    public void testTirarCarta() {
        Carta carta = new Carta("COPAS", 10);
        jugador.recibirCarta(carta);
        jugador.tirarCarta(carta);
        assertEquals(0, jugador.getNumCartas());
    }

    @Test
    public void testQuiereMus() {
        // Simulamos entrada de "SI"
        assertTrue(jugador.quiereMus());
    }

    @Test
    public void testDarseMus() {
        // Simulamos entrada de "2" y dos cartas válidas
        jugador.darseMus();
        assertEquals(0, jugador.getNumCartas());
    }

    @Test
    public void testToString() {
        assertEquals("Juan->", jugador.toString());
    }
}

