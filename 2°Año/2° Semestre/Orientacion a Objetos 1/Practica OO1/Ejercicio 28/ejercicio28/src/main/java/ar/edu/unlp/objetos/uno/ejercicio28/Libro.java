package ar.edu.unlp.objetos.uno.ejercicio28;

import java.time.LocalDate;

public class Libro extends Material{
	
	private String autor;
	private String ubicacion;
	
	public Libro(String titulo, LocalDate fechaIncorporacion, String autor, String ubicacion) {
		super(titulo,fechaIncorporacion);
		this.autor = autor;
		this.ubicacion = ubicacion;
	}
	
	public String getAutor() {
		return this.autor;
	}
	
	public String getUbicacion() {
		return this.ubicacion;
	}
	
}
