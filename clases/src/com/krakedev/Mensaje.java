package com.krakedev;

public class Mensaje {
	private String saludo;
	private String mensaje;
	private String nombre;
	private String apodo;
	
	public Mensaje(String saludo){
		this.saludo = saludo;
	}
	
	public Mensaje(String saludo, String mensaje, String nombre, String apodo){
		this.saludo =mensaje;
		this.mensaje = mensaje;
		this.nombre = nombre;
		this.apodo = apodo;
	}
	
	
	public String getSaludo() {
		return saludo;
	}
	public void setSaludo(String saludo) {
		this.saludo = saludo;
	}
	public String getMensaje() {
		return mensaje;
	}
	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApodo() {
		return apodo;
	}
	public void setApodo(String apodo) {
		this.apodo = apodo;
	}
	public void saludar(){
		System.out.println(saludo);
		
	}
	public void saludarPersona(){
		System.out.println("hola "+ nombre +" tu apodo es "+ apodo);
		
	}

	public void MostrarResultado(){
		System.out.println(mensaje);
		
	}
}
