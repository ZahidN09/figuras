package com.krakedev.figuras;

public class Triangulo extends Figura {
	
	private int lado1;
	private int lado2;
	private int lado3;
	
	public Triangulo(String nombre, String color,int lado1,int lado2,int lado3) {
		super(nombre,color);
		this.lado1 = lado1;
		this.lado2 = lado2;
		this.lado3 = lado3;
	}
	
	@Override
	public int calcularPerimetro() {
		return lado1 + lado2 +lado3;
	}

	@Override
	public double calcularArea() {
		double semiperimetro = this.calcularPerimetro()/2.0;
		double a = semiperimetro - lado1;
		double b = semiperimetro - lado2;
		double c = semiperimetro - lado3;
		return Math.sqrt(semiperimetro*a*b*c);
	}
	
	public int getLado1() {
		return lado1;
	}

	public void setLado1(int lado1) {
		this.lado1 = lado1;
	}

	public int getLado2() {
		return lado2;
	}

	public void setLado2(int lado2) {
		this.lado2 = lado2;
	}

	public int getLado3() {
		return lado3;
	}

	public void setLado3(int lado3) {
		this.lado3 = lado3;
	}
}
