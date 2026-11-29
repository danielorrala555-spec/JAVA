package com.krakedev;

public class TestRectangulo {

	public static void main(String[] args) {
		Rectangulo r1 = new Rectangulo(10);
		
		r1.setBase(13);
		r1.setAltura(15);
		
		int ResultadoArea = r1.CalcularArea();
		
		System.out.println("resultado del area es :"+ResultadoArea);
		
		Rectangulo r2 = new Rectangulo(5, 2);
		
		r2.setBase(8);
		r2.setAltura(10);
		
		int ResultadoArea2 = r2.CalcularArea();
		System.out.println("resultado 2 del area es :"+ ResultadoArea2);
		
		double  ResultadoPereimetro = r2.CalculaPerimetro();
		System.out.println("resultado 2 del perimtro es :"+ ResultadoPereimetro);
		
		
		

	}

}
