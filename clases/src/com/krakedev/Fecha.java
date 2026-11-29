package com.krakedev;

public class Fecha {
	private int dia;
	private int mes;
	private int año;
	
	public Fecha(int dia) {
		this.dia = dia;
	}
	
	public Fecha(int dia, int mes, int año) {
		this.dia = dia;
		this.mes = mes;
		this.año = año;
		
		
	}
	
	public int GetDia() {	
		return dia;
	}
	
	public int GetMes() {	
		return mes;
	}
	
	public int GetAño() {	
		return año;
	}
	
	public void SetDia(int nuevoDia) {
		 dia = nuevoDia;
	}
	
	public void SetMes(int nuevoMes) {
		 mes = nuevoMes;
	}
	
	public void SetAño(int nuevoAño) {
		 año = nuevoAño;
	}

}
