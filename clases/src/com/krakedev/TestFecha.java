package com.krakedev;

public class TestFecha {

	public static void main(String[] args) {
		Fecha f1 = new Fecha();
		f1.SetDia(14);
		f1.SetMes(5);
		f1.SetAño(2026);
		System.out.println("el dia es "+ f1.GetDia());
		System.out.println("el mes es "+ f1.GetMes());
		System.out.println("el año es "+ f1.GetAño());

	}

}
