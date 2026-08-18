package com.krakedev.alien;

public class Alien {
	
	private int tamanio;
	private String color;
	private int numeroOjos;
	private int numeroBrazos;
	private int numeroPies;
	private double precioExtremidad;
	private double precioOjo;
	private double precioCuerpo;
	
	public Alien(int tamanio, String color) {
		if (tamanio >= 5 & tamanio <= 30) {
			this.tamanio = tamanio;
		} else {
			this.tamanio = 15;
		}
		this.color = color;
        this.precioCuerpo = this.tamanio * 0.20;
        this.precioExtremidad = this.tamanio * 0.10;
        this.precioOjo = this.tamanio * 0.05;
	}

	public int getTamanio() {
		return tamanio;
	}

	public String getColor() {
		return color;
	}

	public int getNumeroOjos() {
		return numeroOjos;
	}

	public int getNumeroBrazos() {
		return numeroBrazos;
	}

	public int getNumeroPies() {
		return numeroPies;
	}

	public double getPrecioExtremidad() {
		return precioExtremidad;
	}

	public double getPrecioOjo() {
		return precioOjo;
	}

	public double getPrecioCuerpo() {
		return precioCuerpo;
	}
	
	public void imprimir() {
		System.out.println("Tamaño: " + tamanio + "cm");
		System.out.println("Color: " + color);
		System.out.println("Cantidad de Ojos: " + numeroOjos);
		System.out.println("Cantidad de Brazos: " + numeroBrazos);
		System.out.println("Cantidad de Pies: " + numeroPies);
		System.out.println("Precio por Extremidad: " + precioExtremidad);
		System.out.println("Precio por Ojo: " + precioOjo);
		System.out.println("Precio por el Cuerpo: " + precioCuerpo);
	}
	
	public boolean agregarBrazos(int cantidad) {
		int numeroExtremidades;
		numeroExtremidades = numeroBrazos + numeroPies + cantidad;
		if (numeroExtremidades <= 10) {
			numeroBrazos = numeroBrazos + cantidad;
			return true;
		} else {
			return false;
		}
	}
	
	public boolean agregarPiernas(int cantidad) {
		int numeroExtremidades;
		numeroExtremidades = numeroBrazos + numeroPies + cantidad;
		if (numeroExtremidades <= 10) {
			numeroPies = numeroPies + cantidad;
			return true;
		} else {
			return false;
		}
	}
	
	public boolean agregarOjos(int cantidad) {
	    int maximoOjos;
	    
		if (tamanio >= 5 & tamanio <= 10) {
			maximoOjos = 3;
		} else if (tamanio > 10 && tamanio <= 20) {
			maximoOjos = 5;
		} else {
			maximoOjos = 7;
		}
		
	    if (numeroOjos + cantidad <= maximoOjos) {
	        numeroOjos += cantidad;
	        return true;
	    }

	    return false;
	}
	
	
}
