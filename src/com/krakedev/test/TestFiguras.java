package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

	public static void main(String[] args) {
		
		Figura fig1 = new Figura();
		Cuadrado cuad1 = new Cuadrado();
		Triangulo tri1 = new Triangulo();
		
		fig1.setNombre("Figura 1");
		fig1.setColor("Rojo");
		cuad1.setNombre("Cuadrado 1");
		cuad1.setColor("Azúl");
		tri1.setNombre("Triangulo 1");
		tri1.setColor("Verde");
		
		System.out.println(fig1);
		System.out.println(cuad1);
		System.out.println(tri1);

	}

}
