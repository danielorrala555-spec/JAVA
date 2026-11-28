package com.krakedev;

public class Calculadora {
	
	private double a;
	private double b;
	private double c;
	private double precio;
	private double producto;
	private double descuento;
	
	public double getProducto() {
		return producto;
	}

	public void setProducto(double producto) {
		this.producto = producto;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public double getDescuento() {
		return descuento;
	}

	public void setDescuento(double descuento) {
		this.descuento = descuento;
	}

	public double getC() {
		return c;
	}

	public void setC(double c) {
		this.c = c;
	}

	public double getA() {
		return a;
	}

	public void setA(double a) {
		this.a = a;
	}

	public double getB() {
		return b;
	}

	public void setB(double b) {
		this.b = b;
	}

	public double Sumar() {
		
		double resultado;
	resultado = a + b ;
	return resultado;
	}
	
	public double restar() {
		
		double resultado;
		resultado = a - b;
		return resultado;
	}
public double Multiplicar() {
		
		double resultado;
	resultado = a * b ;
	return resultado;
	}

public double Diovidir() {
	
	double resultado;
resultado = a / b ;
return resultado;
}

public double Promedio() {
	
	double resultado;
	resultado = (a + b + c)/3 ;
	return resultado;
}
public double CalcularDescuento() {
	double ResultadoDescuento =precio - (precio * descuento/100);
	return ResultadoDescuento;
}
	

}
