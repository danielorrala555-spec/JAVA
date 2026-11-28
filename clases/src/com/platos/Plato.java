package com.platos;

public class Plato {
	private String nombre;
	private String tipo;
	private Float Precio;
	private Boolean disponible;
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public Float getPrecio() {
		return Precio;
	}
	public void setPrecio(Float precio) {
		Precio = precio;
	}
	public Boolean getDisponible() {
		return disponible;
	}
	public void setDisponible(Boolean disponible) {
		this.disponible = disponible;
	}

}
