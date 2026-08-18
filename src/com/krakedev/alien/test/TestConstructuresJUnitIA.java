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
    
    @Test
    public void testAgregarBrazosCasoValido() {
        Alien alien = new Alien(20, "Verde");

        boolean resultado = alien.agregarBrazos(4);

        assertEquals(true, resultado);
        assertEquals(4, alien.getNumeroBrazos());
    }

    @Test
    public void testAgregarPiernasCasoValido() {
        Alien alien = new Alien(20, "Verde");

        boolean resultado = alien.agregarPiernas(4);

        assertEquals(true, resultado);
        assertEquals(4, alien.getNumeroPies());
    }

    @Test
    public void testLimiteExactoDe10Extremidades() {
        Alien alien = new Alien(20, "Verde");

        boolean resultado = alien.agregarBrazos(10);

        assertEquals(true, resultado);
        assertEquals(10, alien.getNumeroBrazos());
    }

    @Test
    public void testExcedeLimiteDe10Extremidades() {
        Alien alien = new Alien(20, "Verde");

        alien.agregarBrazos(10);

        boolean resultado = alien.agregarPiernas(1);

        assertEquals(false, resultado);
        assertEquals(10, alien.getNumeroBrazos());
        assertEquals(0, alien.getNumeroPies());
    }

    @Test
    public void testCasoCombinadoBrazosYPiernas() {
        Alien alien = new Alien(20, "Verde");

        boolean resultadoBrazos = alien.agregarBrazos(4);
        boolean resultadoPiernas = alien.agregarPiernas(6);

        assertEquals(true, resultadoBrazos);
        assertEquals(true, resultadoPiernas);

        assertEquals(4, alien.getNumeroBrazos());
        assertEquals(6, alien.getNumeroPies());
    }

    @Test
    public void testCasoCombinadoExcediendoLimite() {
        Alien alien = new Alien(20, "Verde");

        alien.agregarBrazos(6);

        boolean resultado = alien.agregarPiernas(5);

        assertEquals(false, resultado);

        assertEquals(6, alien.getNumeroBrazos());
        assertEquals(0, alien.getNumeroPies());
    }


    @Test
    public void testAgregarOjosCasoValido() {
        Alien alien = new Alien(8, "Verde");

        boolean resultado = alien.agregarOjos(3);

        assertEquals(true, resultado);
        assertEquals(3, alien.getNumeroOjos());
    }

    @Test
    public void testAgregarOjosExcedeLimite() {
        Alien alien = new Alien(8, "Verde");

        boolean resultado = alien.agregarOjos(4);

        assertEquals(false, resultado);
        assertEquals(0, alien.getNumeroOjos());
    }

    @Test
    public void testLimiteOjosTamanioMedio() {
        Alien alien = new Alien(15, "Rojo");

        boolean resultado = alien.agregarOjos(5);

        assertEquals(true, resultado);
        assertEquals(5, alien.getNumeroOjos());
    }

    @Test
    public void testLimiteOjosTamanioGrande() {
        Alien alien = new Alien(25, "Azul");

        boolean resultado = alien.agregarOjos(7);

        assertEquals(true, resultado);
        assertEquals(7, alien.getNumeroOjos());
    }

    @Test
    public void testAgregarOjosEnVariasOperaciones() {
        Alien alien = new Alien(15, "Amarillo");

        assertEquals(true, alien.agregarOjos(3));
        assertEquals(true, alien.agregarOjos(2));

        assertEquals(5, alien.getNumeroOjos());
    }

    @Test
    public void testPrecioTotalSinExtremidadesNiOjos() {
        Alien alien = new Alien(20, "Verde");

        assertEquals(0.0, alien.getPrecioTotal());
    }

    @Test
    public void testPrecioTotalConBrazos() {
        Alien alien = new Alien(20, "Verde");

        alien.agregarBrazos(3);

        assertEquals(10.0, alien.getPrecioTotal());
    }

    @Test
    public void testPrecioTotalConPiernas() {
        Alien alien = new Alien(20, "Verde");

        alien.agregarPiernas(2);

        assertEquals(8.0, alien.getPrecioTotal());
    }

    @Test
    public void testPrecioTotalConOjos() {
        Alien alien = new Alien(20, "Verde");

        alien.agregarOjos(5);

        assertEquals(9.0, alien.getPrecioTotal());
    }

    @Test
    public void testPrecioTotalCombinado() {
        Alien alien = new Alien(20, "Verde");

        alien.agregarBrazos(3);
        alien.agregarPiernas(2);
        alien.agregarOjos(5);

        assertEquals(19.0, alien.getPrecioTotal());
    }

    @Test
    public void testPrecioTotalSeActualizaAutomaticamente() {
        Alien alien = new Alien(20, "Verde");

        alien.agregarBrazos(2);
        assertEquals(8.0, alien.getPrecioTotal());

        alien.agregarPiernas(2);
        assertEquals(12.0, alien.getPrecioTotal());

        alien.agregarOjos(3);
        assertEquals(15.0, alien.getPrecioTotal());
    }

    @Test
    public void testPrecioNoCambiaCuandoExcedeLimiteExtremidades() {
        Alien alien = new Alien(20, "Verde");

        alien.agregarBrazos(10);

        assertEquals(24.0, alien.getPrecioTotal());

        boolean resultado = alien.agregarPiernas(1);

        assertEquals(false, resultado);

        assertEquals(24.0, alien.getPrecioTotal());
    }

    @Test
    public void testPrecioNoCambiaCuandoExcedeLimiteOjos() {
        Alien alien = new Alien(20, "Verde");

        alien.agregarOjos(5);

        assertEquals(9.0, alien.getPrecioTotal());

        boolean resultado = alien.agregarOjos(1);

        assertEquals(false, resultado);

        assertEquals(9.0, alien.getPrecioTotal());
    }
}
