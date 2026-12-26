package ar.edu.unlp.info.oo1.parcial2;

import java.time.LocalDate;

public class SuscripcionPackPromo extends Suscripcion{
	
	private int cantidadDias;
	private double precioPorDia;
	
	public SuscripcionPackPromo(LocalDate fechaInicio, int cantidadDias, double precioPorDia) {
		super(fechaInicio);
		this.cantidadDias = cantidadDias;
		this.precioPorDia = precioPorDia;
	}
	
	@Override
	public double montoAPagar(LocalDate fechaPago) {
		double costo = this.precioPorDia * this.cantidadDias;
		double recargo = this.calcularRegargo(fechaPago, costo);
		return this.calcularMontoConIVA(costo+recargo);
	}
	
}
