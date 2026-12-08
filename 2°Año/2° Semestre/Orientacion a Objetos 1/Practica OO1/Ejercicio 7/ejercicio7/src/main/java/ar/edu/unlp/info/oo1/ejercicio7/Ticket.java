	package ar.edu.unlp.info.oo1.ejercicio7;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Ticket {
	
	private LocalDate fecha;
	private List<Producto> productos;
	
	public Ticket(LocalDate fecha, List<Producto> productos) {
		this.fecha = fecha;
		this.productos = new ArrayList<Producto>(productos);
	}

	public LocalDate getFecha() {
		return fecha;
	}
	
	public double impuesto() {
		return this.getPrecioTotal() * 21 / 100;
	}

	public int getCantidadDeProductos() {
		return this.productos.size();
	}

	public double getPesoTotal() {
		double peso = 0;
		for(Producto p : this.productos) {
			peso += p.getPeso();
		}
		return peso;
	}

	public double getPrecioTotal() {
		double total = 0;
		for (Producto p : this.productos) {
			total += p.getPrecio();
		}
		return total	;
	}
	
	
}
