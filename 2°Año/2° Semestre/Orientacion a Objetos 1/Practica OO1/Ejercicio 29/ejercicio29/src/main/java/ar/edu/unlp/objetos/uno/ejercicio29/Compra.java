package ar.edu.unlp.objetos.uno.ejercicio29;

import java.time.LocalDate;

public class Compra {

	private LocalDate fecha;
	private double monto;
	
	public Compra(LocalDate fecha, double monto) {
		this.fecha = fecha;
		this.monto = monto;
	}
	
	public LocalDate getFecha() {
		return this.fecha;
	}
	
	public double monto() {
		return this.monto;
	}
	
}
