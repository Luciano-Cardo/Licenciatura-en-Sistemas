package ar.edu.unlp.info.oo1.parcial3;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EntradaDevolucionFlexible implements TipoDevolucion{

	private double precioSeguro;
	
	public EntradaDevolucionFlexible(double precioSeguro) {
		this.precioSeguro = precioSeguro;
	}
	
	@Override
	public double calcularReembolso(Entrada entrada, LocalDate fechaCancelacion) {
		long diasDesdeCompra = ChronoUnit.DAYS.between(entrada.getFechaCompra(), fechaCancelacion);
		long diasRestantes = ChronoUnit.DAYS.between(fechaCancelacion, entrada.getFechaEvento());
		if(diasRestantes <= 0) {
			return 0.0;
		}
		if(diasDesdeCompra < 3) {
			return entrada.getPrecioPagado() + this.precioSeguro;
		}
		return entrada.getPrecioPagado() * 0.5;
	}
	
}
