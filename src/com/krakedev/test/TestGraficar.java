package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Hexagono;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestGraficar {

	public static void main(String[] args) {

		Graficador graficador = new Graficador();
		//Figura fig1 = new Figura("Figura 1","Rojo");
		Rectangulo rec1 = new Rectangulo("Rectángulo 1", "Amarillo",3,4);
		Cuadrado cuad1 = new Cuadrado("Cuadrado 1","Azúl",5);
		Triangulo tri1 = new Triangulo("Triangulo 1","Verde",2,2,2);
		TrianguloRectangulo triRec1 = new TrianguloRectangulo("Triangulo 1","Verde",3,4);
		Hexagono hex1 = new Hexagono("Hexagono 1","Verde",10);
		
		//graficador.graficar(fig1);
		graficador.graficar(rec1);
		graficador.graficar(cuad1);
		graficador.graficar(tri1);
		graficador.graficar(triRec1);
		graficador.graficar(hex1);
	}

}
