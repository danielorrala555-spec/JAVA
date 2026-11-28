package com.krakedev;

public class TestMensaje {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mensaje m1 = new Mensaje();
		m1.setSaludo("hola, como estas?");
		m1.saludar();
		m1.setNombre("jose");
		m1.setApodo("la pulga");
		
		m1.saludarPersona();

	}

}
