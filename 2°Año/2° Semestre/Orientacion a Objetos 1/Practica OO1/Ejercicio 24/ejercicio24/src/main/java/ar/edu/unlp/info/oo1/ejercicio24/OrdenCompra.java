package ar.edu.unlp.info.oo1.ejercicio24;

import java.time.LocalDate;

public class OrdenCompra extends Orden {

	private double precioEnvio;

	public OrdenCompra(LocalDate fecha, String domicilio, double precioEnvio) {
		super(fecha, domicilio);
		this.precioEnvio = precioEnvio;
	}

	public double getPrecioEnvio() {
		return this.precioEnvio;
	}

	@Override
	protected double calcularCostoBase() {
		return this.costoDeLosProductos();
	}

	@Override
	protected boolean correspondeDescuento() {
		return this.cantidadDeProductos() >= 5;
	}
}