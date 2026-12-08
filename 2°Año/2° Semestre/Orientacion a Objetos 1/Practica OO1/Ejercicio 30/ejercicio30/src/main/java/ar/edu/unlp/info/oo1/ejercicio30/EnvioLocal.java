package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;

public class EnvioLocal extends Envio {

	private boolean entregaRapida;

	public EnvioLocal(LocalDate fechaDeDespacho, String direccionOrigen, String direccionDestino,double pesoEnGramos, boolean entregaRapida) {
		super(fechaDeDespacho, direccionOrigen, direccionDestino, pesoEnGramos);
		this.entregaRapida = entregaRapida;
	}

	public boolean esEntregaRapida() {
		return this.entregaRapida;
	}

	@Override
	public double calcularCosto() {
		if (this.entregaRapida) {
			return 1000 + 500;
		}
		return 1000;
	}
}