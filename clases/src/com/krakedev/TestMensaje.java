package com.krakedev;

public class TestMensaje {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mensaje m1 = new Mensaje("hola, como estas?");
		m1.setMensaje("================mensale 1================");
		m1.MostrarResultado();
		m1.saludar();
		Mensaje m2 = new Mensaje("","","","");
		m2.setMensaje("================mensale 2================");
		m2.setNombre("jose");
		m2.setApodo("la pulga");
		m2.MostrarResultado();
		
		m2.saludarPersona();

	}

}
