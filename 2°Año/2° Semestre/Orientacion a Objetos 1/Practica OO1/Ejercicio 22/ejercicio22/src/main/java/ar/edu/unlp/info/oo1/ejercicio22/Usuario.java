package ar.edu.unlp.info.oo1.ejercicio22;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

	private String nombre;
	private String direccion;
	private String dni;
	private List<Propiedad> propiedades;

	public Usuario(String nombre, String direccion, String dni) {
		this.nombre = nombre;
		this.direccion = direccion;
		this.dni = dni;
		this.propiedades = new ArrayList<Propiedad>();
	}

	public String getNombre() {
		return this.nombre;
	}

	public String getDireccion() {
		return this.direccion;
	}

	public String getDni() {
		return this.dni;
	}

	public void agregarPropiedad(Propiedad propiedad) {
		this.propiedades.add(propiedad);
	}

	public List<Propiedad> getPropiedades() {
		return new ArrayList<Propiedad>(this.propiedades);
	}

	public double calcularIngresos(DateLapse periodo) {
		double total = this.propiedades.stream().mapToDouble(propiedad -> propiedad.calcularPrecioDeReservasEn(periodo)).sum();
		return total * 0.75;
	}
}