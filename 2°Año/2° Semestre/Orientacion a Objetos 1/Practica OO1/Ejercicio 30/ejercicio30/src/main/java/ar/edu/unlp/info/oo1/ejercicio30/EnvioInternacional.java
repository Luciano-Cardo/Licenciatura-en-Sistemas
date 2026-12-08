package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;

public class EnvioInternacional extends Envio {

	private boolean entregaRapida;

	public EnvioInternacional(LocalDate fechaDeDespacho, String direccionOrigen, String direccionDestino, double pesoEnGramos, boolean entregaRapida) {
		super(fechaDeDespacho, direccionOrigen, direccionDestino, pesoEnGramos);
		this.entregaRapida = entregaRapida;
	}

	public boolean esEntregaRapida() {
		return this.entregaRapida;
	}

	@Override
	public double calcularCosto() {
		double costo = 5000 + this.getPesoEnGramos() * this.costoPorGramo();
		if (this.entregaRapida) {
			costo += 800;
		}
		return costo;
	}

	private double costoPorGramo() {
		if (this.getPesoEnGramos() <= 1000) {
			return 10;
		}
		return 12;
	}
}