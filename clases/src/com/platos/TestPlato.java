package com.platos;

public class TestPlato {

	public static void main(String[] args) {
		Plato p;
		p = new Plato();
		System.out.println("=============plato A creado============");
		System.out.println("nombre: "+p.getNombre());
		System.out.println("tipo: "+p.getTipo());
		System.out.println("Precio: "+p.getPrecio());
		System.out.println("disponible: "+p.getDisponible());
		
		
		System.out.println("=============plato B creado============");
		System.out.println("nombre: "+p.getNombre());
		System.out.println("tipo: "+p.getTipo());
		System.out.println("Precio: "+p.getPrecio());
		System.out.println("disponible: "+p.getDisponible());

		
		
		System.out.println("=============plato C creado============");
		System.out.println("nombre: "+p.getNombre());
		System.out.println("tipo: "+p.getTipo());
		System.out.println("Precio: "+p.getPrecio());
		System.out.println("disponible: "+p.getDisponible());
		
		p.setNombre("Ceviche de camarón");
		p.setTipo("plato fuerte");
		p.setPrecio(5.50f);
		p.setDisponible(true);
		
		System.out.println("=============plato A valor asignado============");
		System.out.println("nombre: "+p.getNombre());
		System.out.println("tipo: "+p.getTipo());
		System.out.println("Precio: "+p.getPrecio());
		if(p.getDisponible()) {
		System.out.println("disponible: si ");
		}else{
		System.out.println("disponible: no ");
		}
		
		
		p.setNombre("Patacones");
		p.setTipo("entrada");
		p.setPrecio(2.50f);
		p.setDisponible(false);
		
		System.out.println("=============plato B valor asignado============");
		System.out.println("nombre: "+p.getNombre());
		System.out.println("tipo: "+p.getTipo());
		System.out.println("Precio: "+p.getPrecio());
		if(p.getDisponible()) {
			System.out.println("disponible: si ");
		}else{
			System.out.println("disponible: no ");
		}

		p.setNombre("helado de fresa mora");
		p.setTipo("postre");
		p.setPrecio(3.50f);
		p.setDisponible(true);
		
		System.out.println("=============plato C valor asignado============");
		System.out.println("nombre: "+p.getNombre());
		System.out.println("tipo: "+p.getTipo());
		System.out.println("Precio: "+p.getPrecio());
		if(p.getDisponible()) {
			System.out.println("disponible: si ");
		}else{
			System.out.println("disponible: no ");
		}

	}

}
