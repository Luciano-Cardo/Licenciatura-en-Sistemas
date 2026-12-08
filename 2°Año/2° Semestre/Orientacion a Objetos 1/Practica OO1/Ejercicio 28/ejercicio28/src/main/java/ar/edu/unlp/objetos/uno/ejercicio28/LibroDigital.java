package ar.edu.unlp.objetos.uno.ejercicio28;

import java.time.LocalDate;

public class LibroDigital extends MaterialDigital{
	
	private String autor;
	
	public LibroDigital(String titulo, LocalDate fechaIncorporacion, String nombreArchivo, double pesoArchivoMB, String autor){
		super(titulo,fechaIncorporacion,nombreArchivo,pesoArchivoMB);
		this.autor = autor;
	}
	
	public String getAutor() {
		return this.autor;
	}
	
	@Override
	protected String getCarpeta() {
		return "libros";
	}
	
}
