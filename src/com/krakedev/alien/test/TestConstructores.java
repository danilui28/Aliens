package com.krakedev.alien.test;

import com.krakedev.alien.Alien;

public class TestConstructores {

	public static void main(String[] args) {
		Alien marciano1 = new Alien(35, "rojo");
		Alien marciano2 = new Alien(8, "azul");
		
        System.out.println("=== ALIEN 1 ===");
        marciano1.imprimir();

        System.out.println();

        System.out.println("=== ALIEN 2 ===");
        marciano2.imprimir();
	
	}

}
