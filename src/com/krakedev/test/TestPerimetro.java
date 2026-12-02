package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Rectangulo;

public class TestPerimetro {

	public static void main(String[] args) {
		Figura fig1 = new Figura("Figura 1","Rojo");
		Rectangulo rec1 = new Rectangulo("Rectángulo 1", "Amarillo",3,4);
		Cuadrado cuad1 = new Cuadrado("Cuadrado 1","Azúl",5);
		
		int perimetroFig1 = fig1.calcularPerimetro();
		int perimetroRec1 = rec1.calcularPerimetro();
		int perimetroCuad1 = cuad1.calcularPerimetro();
		
		System.out.println("Perímetro " + fig1.getNombre() + " = " + perimetroFig1);
		System.out.println("Perímetro " + rec1.getNombre() + " = " + perimetroRec1);
		System.out.println("Perímetro " + cuad1.getNombre() + " = " + perimetroCuad1);

	}

}
