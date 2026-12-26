package ar.edu.unlp.info.oo1.parcial2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Usuario {
	
	private String nombre;
	private String email;
	private List<Suscripcion> suscripciones;
	
	public Usuario(String nombre, String email) {
		this.nombre = nombre;
		this.email =  email;
		this.suscripciones = new ArrayList<>();
	}
	
	public double montoAPagar (LocalDate fechaPago) {
		double total = 0;
		total = this.suscripciones.stream().mapToDouble(s -> s.montoAPagar(fechaPago)).sum();
		return total;
	}
	
}
