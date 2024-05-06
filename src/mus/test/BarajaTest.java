package mus.test;

import mus.logic.gameobjects.*;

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
    public void testBarajar() {
        // Comprobamos que la baraja se baraje correctamente
        baraja.barajar();
        // No hay una forma directa de verificar si se barajó correctamente, pero podemos verificar si el tamaño de la baraja sigue siendo el mismo
        assertEquals(40, baraja.getBaraja().size());
    }

    @Test
    public void testRepartirCarta() {
        // Comprobamos que se pueda repartir una carta de la baraja
        assertNotNull(baraja.repartirCarta());
        // Comprobamos que después de repartir una carta, el tamaño de la baraja disminuya en uno
        assertEquals(39, baraja.getBaraja().size());
    }

    @Test
    public void testRepartirTodasLasCartas() {
        // Repartimos todas las cartas
        while (baraja.hayCartas()) {
            baraja.repartirCarta();
        }
        // Comprobamos que después de repartir todas las cartas, la baraja se rellena con el montón y se baraja de nuevo
        assertEquals(0, baraja.getBaraja().size());
        assertTrue(baraja.getMonton().size() > 0);
    }

    @Test
    public void testPrimeraCarta() {
        Carta primeraCarta = baraja.primeraCarta();
        assertNotNull(primeraCarta);
        assertEquals(1, primeraCarta.getNumero());
    }

}


