package ar.edu.unlp.objetos.uno.ejercicio28;

import java.time.LocalDate;
import java.time.Period;

public abstract class Material {
	
	private String titulo;
	private LocalDate fechaIncorporacion;
	
	public Material(String titulo, LocalDate fechaIncorporacion) {
		this.titulo = titulo;
		this.fechaIncorporacion = fechaIncorporacion;
	}
	
	public String getTitulo() {
		return this.titulo;
	}
	
	public LocalDate getFechaIncorporacion() {
		return this.fechaIncorporacion;
	}
	
	public int antiguedad(){
		return Period.between(this.fechaIncorporacion,LocalDate.now()).getYears();
	}
	
	public boolean incorporadoAntesDeAnio(int anio) {
		return this.fechaIncorporacion.getYear() < anio;
	}
	
}
