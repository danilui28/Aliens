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
	
	
}
