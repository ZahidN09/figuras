package com.krakedev.figuras;

public class Graficador {

	public void graficar(Figura figura) {
	    System.out.printf("Graficando %s de color %s con perímetro %d con área %.2f%n",
	            figura.getNombre(),
	            figura.getColor(),
	            figura.calcularPerimetro(),
	            figura.calcularArea());
	}


}