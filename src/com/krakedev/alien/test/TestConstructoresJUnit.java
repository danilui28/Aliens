package com.krakedev.alien.test;
import com.krakedev.alien.Alien;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TestConstructoresJUnit {
	    @Test
	    public void testProbarFuncion() {
	        Alien alien = new Alien(24, "Morado");

	        assertEquals(24, alien.getTamanio());
	        assertEquals("Morado", alien.getColor());
	    }
	    
	}

