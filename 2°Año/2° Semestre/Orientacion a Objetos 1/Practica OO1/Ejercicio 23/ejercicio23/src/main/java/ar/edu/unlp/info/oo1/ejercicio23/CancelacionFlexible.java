package ar.edu.unlp.info.oo1.ejercicio23;

import java.time.LocalDate;

public class CancelacionFlexible implements PoliticaDeCancelacion {

	public double calcularReembolso(Reserva reserva, LocalDate fechaDeCancelacion) {
		return reserva.calcularPrecio();
	}
	
}