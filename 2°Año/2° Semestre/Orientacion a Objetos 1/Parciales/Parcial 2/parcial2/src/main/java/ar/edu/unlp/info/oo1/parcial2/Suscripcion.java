package ar.edu.unlp.info.oo1.parcial2;

import java.time.LocalDate;

public abstract class Suscripcion {

	private LocalDate fechaInicio;
	
	public Suscripcion(LocalDate fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	
	public double calcularMontoConIVA(double valor) {
		double iva = valor * 0.21;
		return valor+iva;
	}
	
	public double calcularRegargo(LocalDate fechaPago, double monto) {
		if(fechaPago.isAfter(this.fechaInicio)) {
			return monto * 0.3;
		}
		return 0.0;
	}
	
	public abstract double montoAPagar(LocalDate fechaPago);
	
}
