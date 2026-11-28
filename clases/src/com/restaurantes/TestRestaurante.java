package com.restaurantes;

public class TestRestaurante {

	public static void main(String[] args) {
		Restaurante v;
		v = new Restaurante();
		System.out.println("=========Restaurante 1 creado=======");
		System.out.println("nombre :"+v.getNombre());
		System.out.println("direccione :"+v.getDireccion());
		System.out.println("calificacion :"+v.getCalificacion());
		
		System.out.println("=========Restaurante 2 creado=======");
		System.out.println("nombre :"+v.getNombre());
		System.out.println("direccione :"+v.getDireccion());
		System.out.println("calificacion :"+v.getCalificacion());
		
		v.setNombre("pollo campero");
		v.setDireccion("avenida 8 de octubre");
		v.setCalificacion(9.00f);
	
		
		System.out.println("=========Restaurante 1 asignado=======");
		System.out.println("nombre :"+v.getNombre());
		System.out.println("direccione :"+v.getDireccion());
		System.out.println("calificacion :"+v.getCalificacion());
		
		v.setNombre("rukito");
		v.setDireccion("diagonal mol del sol");
		v.setCalificacion(9.5f);
	
		
		System.out.println("=========Restaurante 2 asignado=======");
		System.out.println("nombre :"+v.getNombre());
		System.out.println("direccione :"+v.getDireccion());
		System.out.println("calificacion :"+v.getCalificacion());
		
		
	}

}
