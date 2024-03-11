package mus.test;

import mus.gameobjects.*;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class ManoTest {

    private Mano mano;

    @Before
    public void setUp() {
        mano = new Mano();
    }

    @Test
    public void testGetMano() {
        assertNotNull(mano.getMano());
    }

    @Test
    public void testGetNumCartas() {
        assertEquals(0, mano.getNumCartas());
    }

    @Test
    public void testAdd() {
        Carta carta = new Carta("OROS", 7);
        mano.add(carta);
        assertEquals(1, mano.getNumCartas());
    }

    @Test
    public void testRemove() {
        Carta carta = new Carta("COPAS", 10);
        mano.add(carta);
        mano.remove(carta);
        assertEquals(0, mano.getNumCartas());
    }

    @Test
    public void testTienePares() {
        Carta carta1 = new Carta("OROS", 7);
        Carta carta2 = new Carta("ESPADAS", 7);
        mano.add(carta1);
        mano.add(carta2);
        assertTrue(mano.tienePares());
    }


    @Test
    public void testToString() {
        Carta carta1 = new Carta("BASTOS", 5);
        Carta carta2 = new Carta("COPAS", 8);
        mano.add(carta1);
        mano.add(carta2);
        assertEquals("[5,BASTOS] - [8,COPAS] -", mano.toString());
    }
}

