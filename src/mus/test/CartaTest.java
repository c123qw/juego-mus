package mus.test;

import static org.junit.Assert.*;
import org.junit.Test;
import mus.logic.gameobjects.*;

public class CartaTest {


    @Test
    public void testGetNumero() {
        Carta carta = new Carta("ESPADAS", 10);
        assertEquals(10, carta.getNumero());
    }

    @Test
    public void testGetValor() {
        Carta carta = new Carta("COPAS", 3);
        assertEquals(3, carta.getValor());
    }


    @Test
    public void testValorOf() {
        assertEquals(1, Carta.valorOf(2));
        assertEquals(10, Carta.valorOf(11));
        assertEquals(10, Carta.valorOf(12));
    }

    @Test
    public void testToString() {
        Carta carta = new Carta("ESPADAS", 8);
        assertEquals("8ESPADAS", carta.toString());
    }
}

