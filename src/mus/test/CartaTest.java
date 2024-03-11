package mus.test;

import static org.junit.Assert.*;
import org.junit.Test;
import mus.gameobjects.*;

public class CartaTest {

    @Test
    public void testGetPalo() {
        Carta carta = new Carta("OROS", 7);
        assertEquals("OROS", carta.getPalo());
    }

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
    public void testMostrarCarta() {
        Carta carta = new Carta("BASTOS", 5);
        assertEquals("[5,BASTOS] ", carta.mostrarCarta());
    }

    @Test
    public void testToCarta() {
        Carta carta = Carta.toCarta("2O");
        assertEquals("OROS", carta.getPalo());
        assertEquals(2, carta.getNumero());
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

