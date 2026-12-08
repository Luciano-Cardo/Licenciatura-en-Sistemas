package ar.edu.unlp.objetos.uno.ejercicio35;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
	
	private String nombre;
	private List<Servicio> contratados;
	
	public Usuario(String nombre) {
		this.nombre = nombre;
		this.contratados = new ArrayList<>();
	}
	
	public String getNombre() {
		return this.nombre;
	}
	
	public void agregarServicio(Servicio servicio) {
		this.contratados.add(servicio);
	}
		
	public double calcularGastoTotal() {
		double total = 0;
		total = this.contratados.stream().mapToDouble(servicio -> servicio.calcularPrecio()).sum();
		return total;
	}
	
}
