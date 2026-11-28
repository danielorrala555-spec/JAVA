package com.krakedev;

public class TestCalculadora {

	public static void main(String[] args) {
		Calculadora c1 = new Calculadora();
		System.out.println("==============SUMAR==============");
		double cr;
		c1.setA(6);
		c1.setB(9);
		cr = c1.Sumar();
		System.out.println("resultado suma :"+ cr);
		
		System.out.println("==============RESTAR==============");
		double r2;
		c1.setA(8);
		c1.setB(4);
		r2 = c1.restar();
		System.out.println("resultado resta :"+ r2);
		
		System.out.println("==============MULTIPLICAR==============");
		double m1;
		c1.setA(5);
		c1.setB(7);
		m1 = c1.Multiplicar();
		System.out.println("resultado multiplicacion :"+ m1);
		
		System.out.println("==============DIVIDIR==============");
		double d1;
		c1.setA(25);
		c1.setB(5);
		d1 = c1.Diovidir();
		System.out.println("resultado divicion :"+ d1);
		
		System.out.println("==============PROMEDIO==============");
		double p1;
		c1.setA(40);
		c1.setB(20);
		c1.setC(50);
		
		p1 =c1.Promedio();
		System.out.printf("resultado promedio : %.2f%n", p1);
		
		System.out.println("==============MENSAJE==============");
		
		Mensaje m2 = new Mensaje();
		m2.setMensaje("Ahorita no joven, Salí al almuerzo. Regreso en 15 minutos");
		m2.MostrarResultado();
		
		Calculadora des1 = new Calculadora();
		double resultadoResta;
		des1.setA(100.5);
		des1.setB(40.5);
		 resultadoResta = des1.restar();
		double resultadoDescuento; 
		des1.setPrecio(200.0);
		des1.setProducto(15.0);
		resultadoDescuento =des1.CalcularDescuento();
		
		System.out.println("resultado resta es :" + resultadoResta);
		System.out.println("resultado descuento es :" + resultadoDescuento);
		
	
		
		

	}

}
