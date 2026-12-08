package ar.edu.unlp.info.oo1.ejercicio6;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Presupuesto {
	
	private LocalDate fecha;
	private String cliente;
	private List<Item> items;
	
	public Presupuesto() {
        this.fecha = LocalDate.now();
        this.items = new ArrayList<Item>(); 
    }
	
	public Presupuesto(String cliente) {
        this();
        this.cliente = cliente;
    }
	
	public LocalDate getFecha() {
		return this.fecha;
	}
	
	public String getCliente() {
		return this.cliente;
	}

	public void agregarItem (Item item) {
		this.items.add(item);
	}
	
	public double calcularTotal() {
		double total = 0;
		for (Item item : this.items) {
			total += item.costo();
		}
		return total;
	}
	
}
