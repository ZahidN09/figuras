package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Rectangulo;

public class TestGraficar {

	public static void main(String[] args) {

		Graficador graficador = new Graficador();
		Figura fig1 = new Figura("Figura 1","Rojo");
		Rectangulo rec1 = new Rectangulo("Rectángulo 1", "Amarillo",2,3);
		Cuadrado cuad1 = new Cuadrado("Cuadrado 1","Azúl",1);
		
		
		graficador.graficar(fig1);
		graficador.graficar(cuad1);
		graficador.graficar(rec1);

	}

}
