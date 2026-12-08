package ar.edu.unlp.objetos.uno.ejercicio35;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Servicio {
	
	private LocalDate fechaInicio;
	private LocalDate fechaFin;
	
	public Servicio(LocalDate fechaInicio, LocalDate fechaFin) {
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}
	
	public LocalDate getFechaInicio() {
		return this.fechaInicio;
	}
	
	public LocalDate getFechaFin() {
		return this.fechaFin;
	}
	
	public int calcularDias() {
		long dias = ChronoUnit.DAYS.between(this.fechaInicio, this.fechaFin);
		return (int) dias;
	}
	
	public abstract double calcularPrecio();
	
}
