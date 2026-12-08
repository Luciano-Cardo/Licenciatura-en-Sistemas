package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;

public class EnvioInterurbano extends Envio {

	private double distanciaEnKm;

	public EnvioInterurbano(LocalDate fechaDeDespacho, String direccionOrigen, String direccionDestino, double pesoEnGramos, double distanciaEnKm) {
		super(fechaDeDespacho, direccionOrigen, direccionDestino, pesoEnGramos);
		this.distanciaEnKm = distanciaEnKm;
	}

	public double getDistanciaEnKm() {
		return this.distanciaEnKm;
	}

	@Override
	public double calcularCosto() {
		return this.getPesoEnGramos() * this.costoPorGramo();
	}

	private double costoPorGramo() {
		if (this.distanciaEnKm < 100) {
			return 20;
		}
		if (this.distanciaEnKm <= 500) {
			return 25;
		}
		return 30;
	}
}