package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {

	private String nombre;
	private String direccion;
	private List<Envio> envios;

	public Cliente(String nombre, String direccion) {
		this.nombre = nombre;
		this.direccion = direccion;
		this.envios = new ArrayList<Envio>();
	}

	public String getNombre() {
		return this.nombre;
	}

	public String getDireccion() {
		return this.direccion;
	}

	public List<Envio> getEnvios() {
		return new ArrayList<Envio>(this.envios);
	}

	public void agregarEnvio(Envio envio) {
		this.envios.add(envio);
	}

	public double calcularMontoAPagar(LocalDate inicio, LocalDate fin) {
		double total = this.envios.stream().filter(envio -> envio.fueDespachadoEntre(inicio, fin)).mapToDouble(envio -> envio.calcularCosto()).sum();
		return this.aplicarDescuento(total);
	}

	protected abstract double aplicarDescuento(double monto);
}