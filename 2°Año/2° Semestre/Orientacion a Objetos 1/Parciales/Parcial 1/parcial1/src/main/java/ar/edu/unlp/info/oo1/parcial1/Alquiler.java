package ar.edu.unlp.info.oo1.parcial1;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Alquiler {

	private LocalDate fechaInicio;
	private LocalDate fechaFin;
	
	public Alquiler(LocalDate fechaInicio, LocalDate fechaFin) {
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}
	
	public int calcularDias() {
		return (int) ChronoUnit.DAYS.between(this.fechaInicio,this.fechaFin);
	}
	
	public abstract double calcularCosto();
	
}
