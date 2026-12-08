package ar.edu.unlp.info.oo1.ejercicio34;

import java.time.LocalDate;

public abstract class Actividad {

	private LocalDate fechaDeInicio;
	private String direccionIP;

	public Actividad(LocalDate fechaDeInicio, String direccionIP) {
		this.fechaDeInicio = fechaDeInicio;
		this.direccionIP = direccionIP;
	}

	public LocalDate getFechaDeInicio() {
		return this.fechaDeInicio;
	}

	public String getDireccionIP() {
		return this.direccionIP;
	}

	public boolean fueRealizadaEntre(LocalDate inicio, LocalDate fin) {
		return !this.fechaDeInicio.isBefore(inicio) && !this.fechaDeInicio.isAfter(fin);
	}

	public abstract double calcularMonto();
}