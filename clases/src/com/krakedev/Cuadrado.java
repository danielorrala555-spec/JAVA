package com.krakedev;

public class Cuadrado {
	private double lado;
	
	
	 public double getLado() {
		return lado;
	}

	public void setLado(double lado) {
		this.lado = lado;
	}

	 double CalcularArea() {
		 
		 double area = lado * lado;
		 return area;
	 }
	 
	 double CalculaPerimetro() {
		 double perimetro = lado * 4;
		 return perimetro;
	 }

}
