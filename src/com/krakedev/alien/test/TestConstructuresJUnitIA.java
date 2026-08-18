package com.krakedev.alien.test;
import com.krakedev.alien.Alien;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestConstructuresJUnitIA {
    @Test
    public void testAsignacionAtributos() {
        Alien alien = new Alien(20, "Verde");

        assertEquals(20, alien.getTamanio());
        assertEquals("Verde", alien.getColor());
    }

    @Test
    public void testTamanioMenorAlMinimo() {
        Alien alien = new Alien(3, "Rojo");

        assertEquals(15, alien.getTamanio());
    }

    @Test
    public void testTamanioMayorAlMaximo() {
        Alien alien = new Alien(40, "Azul");

        assertEquals(15, alien.getTamanio());
    }

    @Test
    public void testTamanioDentroDelRango() {
        Alien alien = new Alien(25, "Amarillo");

        assertEquals(25, alien.getTamanio());
    }

    @Test
    public void testPrecioCuerpo() {
        Alien alien = new Alien(20, "Verde");

        assertEquals(4.0, alien.getPrecioCuerpo());
    }

    @Test
    public void testPrecioExtremidad() {
        Alien alien = new Alien(20, "Verde");

        assertEquals(2.0, alien.getPrecioExtremidad());
    }

    @Test
    public void testPrecioOjo() {
        Alien alien = new Alien(20, "Verde");

        assertEquals(1.0, alien.getPrecioOjo());
    }
}
