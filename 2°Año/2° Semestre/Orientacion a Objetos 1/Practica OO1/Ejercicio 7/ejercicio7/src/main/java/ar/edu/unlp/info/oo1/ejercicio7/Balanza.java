package ar.edu.unlp.info.oo1.ejercicio7;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Balanza {

	private List<Producto> productos;
	
	public Balanza() {
		this.productos = new ArrayList<Producto>();
	}
	
	public void ponerEnCero() {
		this.productos.clear();
	}
	
	public void agregarProducto(Producto producto) {
		this.productos.add(producto);
	}
	
	public double getPesoTotal() {
		double peso = 0;
		for (Producto p : this.productos) {
			peso += p.getPeso();
		}
		return peso;
	}
	
	public double getPrecioTotal() {
		double precio = 0;
		for(Producto p : this.productos) {
			precio += p.getPrecio();
		}
		return precio;
	}
	
	public int getCantidadDeProductos() {
		return this.productos.size();
	}
	
	public List<Producto> getProductos() {
        return this.productos;
    }
	
	public Ticket emitirTicket() {
		Ticket t = new Ticket(LocalDate.now(), this.productos);
		return t;
	}
	
}
