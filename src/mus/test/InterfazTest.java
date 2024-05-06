package mus.test;

import mus.logic.gameobjects.*;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class InterfazTest {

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

    @Test
    public void testBarajaCompleta() {
        // Comprobamos que la baraja está completa al inicio
        assertEquals(40, baraja.getBaraja().size());
    }

    @Test
    public void testMontonVacio() {
        // Comprobamos que el montón está vacío al inicio
        assertEquals(0, baraja.getMonton().size());
    }
    
    @Test
    public void testCartasRepartidasIguales() {
        // Comprobamos que todas las cartas se reparten en cantidades iguales
        Baraja[] manos = new Baraja[4];
        for (int i = 0; i < 4; i++) {
            manos[i] = new Baraja();
            manos[i].barajar();
        }
        for (int i = 0; i < 40; i++) {
            assertNotNull(manos[i % 4].repartirCarta());
        }
        for (int i = 0; i < 4; i++) {
            assertEquals(10, manos[i].getMonton().size());
        }
    }

    @Test
    public void testRepartirTodasLasCartasVacias() {
        // Comprobamos que si intentamos repartir más cartas de las que hay, devuelve null
        while (baraja.hayCartas()) {
            baraja.repartirCarta();
        }
        assertNull(baraja.repartirCarta());
    }

    @Test
    public void testMontonBarajado() {
        // Comprobamos que cuando la baraja se rellena con el montón, se baraja de nuevo
        while (baraja.hayCartas()) {
            baraja.repartirCarta();
        }
        baraja.rellenarConMonton();
        assertTrue(baraja.getBaraja().size() > 0);
        assertFalse(baraja.getMonton().contains(baraja.primeraCarta()));
    }

    @Test
    public void testUltimaCarta() {
        // Comprobamos que la última 

}
