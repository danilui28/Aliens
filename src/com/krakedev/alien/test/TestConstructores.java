package com.krakedev.alien.test;

import com.krakedev.alien.Alien;

public class TestConstructores {

	public static void main(String[] args) {
		
		boolean resultado;
		Alien marciano1 = new Alien(35, "rojo");
		Alien marciano2 = new Alien(8, "azul");
		Alien marciano3 = new Alien(13, "verde");
		
        System.out.println("=== ALIEN 1 ===");
        marciano1.imprimir();


        System.out.println();

        System.out.println("=== ALIEN 2 ===");
        marciano2.imprimir();
        
        System.out.println();
        
        System.out.println("=== CASO VÁLIDO ===");
        boolean resultado1 = marciano1.agregarBrazos(6);
        marciano1.imprimir();
        System.out.println("¿Se agregaron los brazos? " + resultado1);
        
        System.out.println();
        
        System.out.println("=== CASO LIMITE ===");
        boolean resultado2 = marciano2.agregarPiernas(12);
        marciano2.imprimir();
        System.out.println("¿Se agregaron los pies? " + resultado2);
        
        System.out.println();
        
        System.out.println("=== CASO COMBINADO ===");
        boolean resultado3 = marciano3.agregarBrazos(6);
        boolean resultado4 = marciano3.agregarPiernas(4);
        marciano3.imprimir();
        System.out.println("¿Se agregaron los brazos? " + resultado3);
        System.out.println("¿Se agregaron los pies? " + resultado4);
	
	}

}
