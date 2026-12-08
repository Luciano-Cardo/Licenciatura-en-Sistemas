package ar.edu.unlp.info.oo1.ejercicio24;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Orden {

	private LocalDate fecha;
	private String domicilio;
	private List<Producto> productos;

	protected Orden(LocalDate fecha, String domicilio) {
		this.fecha = fecha;
		this.domicilio = domicilio;
		this.productos = new ArrayList<Producto>();
	}

	public LocalDate getFecha() {
		return this.fecha;
	}

	public String getDomicilio() {
		return this.domicilio;
	}

	public void agregarProducto(Producto producto) {
		this.productos.add(producto);
	}

	public List<Producto> getProductos() {
		return new ArrayList<Producto>(this.productos);
	}

	public double calcularCosto() {
		double costo = this.calcularCostoBase();
		if (this.correspondeDescuento()) {
			costo -= costo * 0.10;
		}
		return costo;
	}

	protected double costoDeLosProductos() {
		return this.productos.stream().mapToDouble(producto -> producto.getCosto()).sum();
	}

	protected int cantidadDeProductos() {
		return this.productos.size();
	}

	protected abstract double calcularCostoBase();

	protected abstract boolean correspondeDescuento();
}