package com.krakedev;

public class Rectangulo {
	private int Base;
	private int Altura;
	
	public int getBase() {
		return Base;
	}
	public void setBase(int base) {
		Base = base;
	}
	public int getAltura() {
		return Altura;
	}
	public void setAltura(int altura) {
		Altura = altura;
	}
	
	
	int CalcularArea() {
		
		int area = Base * Altura;
		return area;
	}
	 double CalculaPerimetro() {
		 double perimetro = (Base *2 + Altura*2);
		 return perimetro;
		 
	 }

}
