package mus.test;

import mus.gameobjects.*;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class BarajaTest {

    private Baraja baraja;

    @Before
    public void setUp() {
        baraja = new Baraja();
    }

    @Test
    public void testGetBaraja() {
        assertNotNull(baraja.getBaraja());
    }

    @Test
    public void testCartasRestantes() {
        assertEquals(40, baraja.cartasRestantes());
    }

    @Test
    public void testPrimeraCarta() {
        Carta primeraCarta = baraja.primeraCarta();
        assertNotNull(primeraCarta);
        assertEquals(1, primeraCarta.getNumero());
    }

    @Test
    public void testBarajar() {
        baraja.barajar();
        // Verifica que las cartas no estén en el mismo orden
        assertNotEquals(baraja.primeraCarta(), baraja.getBaraja().get(0));
    }

    @Test
    public void testRepartirCarta() {
        int cartasIniciales = baraja.cartasRestantes();
        Carta cartaRepartida = baraja.repartirCarta();
        assertNotNull(cartaRepartida);
        assertEquals(cartasIniciales - 1, baraja.cartasRestantes());
    }
}


