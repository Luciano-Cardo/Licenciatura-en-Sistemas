package ar.edu.unlp.info.oo1.ejercicio23;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class CancelacionModerada implements PoliticaDeCancelacion {

	public double calcularReembolso(Reserva reserva, LocalDate fechaDeCancelacion) {
		long diasHastaElInicio = ChronoUnit.DAYS.between(fechaDeCancelacion,reserva.getPeriodo().getFrom());
		if (diasHastaElInicio >= 7) {
			return reserva.calcularPrecio();
		}
		if (diasHastaElInicio >= 2) {
			return reserva.calcularPrecio() * 0.5;
		}
		return 0;
	}
	
}