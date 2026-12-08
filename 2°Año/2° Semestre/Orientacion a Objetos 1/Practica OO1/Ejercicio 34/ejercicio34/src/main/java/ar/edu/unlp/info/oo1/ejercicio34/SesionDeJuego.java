package ar.edu.unlp.info.oo1.ejercicio34;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SesionDeJuego extends Actividad {

	private int duracion;
	private List<ItemDeJuego> items;

	public SesionDeJuego(LocalDate fechaDeInicio, String direccionIP, int duracion) {
		super(fechaDeInicio, direccionIP);
		this.duracion = duracion;
		this.items = new ArrayList<ItemDeJuego>();
	}

	public int getDuracion() {
		return this.duracion;
	}

	public List<ItemDeJuego> getItems() {
		return new ArrayList<ItemDeJuego>(this.items);
	}

	public void agregarItem(ItemDeJuego item) {
		this.items.add(item);
	}

	@Override
	public double calcularMonto() {
		if (this.duracion > 360) {
			return this.items.stream().mapToDouble(item -> item.precioFinal()).sum();
		}
		return 0;
	}
}