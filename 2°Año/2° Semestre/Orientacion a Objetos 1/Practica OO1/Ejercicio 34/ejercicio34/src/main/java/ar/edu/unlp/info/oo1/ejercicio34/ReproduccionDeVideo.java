package ar.edu.unlp.info.oo1.ejercicio34;

import java.time.LocalDate;

public class ReproduccionDeVideo extends Actividad {

	private int duracionTotal;
	private int duracionEnPublicidad;

	public ReproduccionDeVideo(LocalDate fechaDeInicio, String direccionIP, int duracionTotal, int duracionEnPublicidad) {
		super(fechaDeInicio, direccionIP);
		this.duracionTotal = duracionTotal;
		this.duracionEnPublicidad = duracionEnPublicidad;
	}

	public int getDuracionTotal() {
		return this.duracionTotal;
	}

	public int getDuracionEnPublicidad() {
		return this.duracionEnPublicidad;
	}

	public int duracionReal() {
		return this.duracionTotal - this.duracionEnPublicidad;
	}

	@Override
	public double calcularMonto() {
		return 10 * this.duracionReal();
	}
}