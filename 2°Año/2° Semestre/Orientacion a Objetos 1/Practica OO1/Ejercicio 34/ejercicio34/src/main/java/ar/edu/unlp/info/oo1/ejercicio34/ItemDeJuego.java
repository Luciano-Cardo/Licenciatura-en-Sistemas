package ar.edu.unlp.info.oo1.ejercicio34;

public class ItemDeJuego {

	private String nombre;
	private int cantidad;
	private double precioUnitario;

	public ItemDeJuego(String nombre, int cantidad, double precioUnitario) {
		this.nombre = nombre;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
	}

	public String getNombre() {
		return this.nombre;
	}

	public int getCantidad() {
		return this.cantidad;
	}

	public double getPrecioUnitario() {
		return this.precioUnitario;
	}

	public double precioFinal() {
		return this.cantidad * this.precioUnitario;
	}
}