 package ar.edu.unlp.info.oo1.parcial2;

import java.time.LocalDate;

public class SuscripcionPorUso extends Suscripcion{

	private int cantidadGB;
	private double precioPorGB;
	
	public SuscripcionPorUso(LocalDate fechaInicio, int cantidadGB, double precioPorGB) {
		super(fechaInicio);
		this.cantidadGB = cantidadGB;
		this.precioPorGB = precioPorGB;
	}
	
	@Override
	public double montoAPagar(LocalDate fechaPago) {
		double costo = this.precioPorGB * this.cantidadGB;
		double recargo = this.calcularRegargo(fechaPago, costo);
		return this.calcularMontoConIVA(costo+recargo);
	}
	
}
