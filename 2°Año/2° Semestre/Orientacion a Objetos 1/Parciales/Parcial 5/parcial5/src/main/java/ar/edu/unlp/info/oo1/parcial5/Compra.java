package ar.edu.unlp.info.oo1.parcial5;

import java.util.ArrayList;
import java.util.List;

public class Compra {
	
	private String cliente;
	private List<Item> items;
	
	public Compra(String cliente) {
		this.cliente = cliente;
		this.items = new ArrayList<>();
	}
	
	public void agregarItem(Item item) {
		this.items.add(item);
	}
	
	public double totalAPagar() {
		double total = 0;
		total = this.items.stream().mapToDouble(i -> i.costo()).sum();
		return total;
	}
	
}
