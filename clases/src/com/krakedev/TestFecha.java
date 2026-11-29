package com.krakedev;

public class TestFecha {

	public static void main(String[] args) {
		
		Mensaje m1 = new Mensaje("");
		m1.setMensaje("================mensale 1================");
		m1.MostrarResultado();
		Fecha f0 = new Fecha(11);
		f0.SetDia(14);
		System.out.println("el dia es "+ f0.GetDia());
		System.out.println("el mes es "+ f0.GetMes());
		System.out.println("el año es "+ f0.GetAño());
		
		Mensaje m2 = new Mensaje("");
		m2.setMensaje("================mensale 1================");
		m2.MostrarResultado();
		Fecha f1 = new Fecha(11, 7, 2025);
		f1.SetDia(14);
		f1.SetMes(5);
		f1.SetAño(2026);
		System.out.println("el dia es "+ f1.GetDia());
		System.out.println("el mes es "+ f1.GetMes());
		System.out.println("el año es "+ f1.GetAño());

	}

}
