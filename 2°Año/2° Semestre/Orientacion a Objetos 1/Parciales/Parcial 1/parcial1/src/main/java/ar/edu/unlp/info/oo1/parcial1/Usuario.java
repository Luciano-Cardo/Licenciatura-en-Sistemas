package ar.edu.unlp.info.oo1.parcial1;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
	
	private String nombre;
	private List<Alquiler> alquileres;
	
	public Usuario(String nombre) {
		this.nombre = nombre;
		this.alquileres = new ArrayList<>();
	}
	
	public void agregarAlquiler(Alquiler alquiler) {
		this.alquileres.add(alquiler);
	}
	
	public double calcularGastoTotal() {
		double total = 0;
		total = this.alquileres.stream().mapToDouble(a -> a.calcularCosto()).sum();
		return total;
	}
	
}
