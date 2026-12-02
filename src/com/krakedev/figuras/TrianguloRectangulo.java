package com.krakedev.figuras;

public class TrianguloRectangulo extends Figura{
	
	private int catetoA;
	private int catetoB;
	private double hipotenusa;
	
	public TrianguloRectangulo(String nombre, String color,int catetoA,int catetoB) {
		super(nombre,color);
		this.catetoA = catetoA;
		this.catetoB = catetoB;
		this.hipotenusa = Math.sqrt(catetoA*catetoA + catetoB*catetoB);
	}
	
	public int getCatetoA() {
		return catetoA;
	}

	public int getCatetoB() {
		return catetoB;
	}

	public double getHipotenusa() {
		return hipotenusa;
	}
}
