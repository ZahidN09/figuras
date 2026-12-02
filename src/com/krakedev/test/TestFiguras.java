package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

	public static void main(String[] args) {
		
		Figura fig1 = new Figura("Figura 1","Rojo");
		Cuadrado cuad1 = new Cuadrado("Cuadrado 1","Azúl",1);
		Triangulo tri1 = new Triangulo("Triangulo 1","Verde",1,1,1);
		
		System.out.println(fig1);
		System.out.println(cuad1);
		System.out.println(tri1);

	}

}
