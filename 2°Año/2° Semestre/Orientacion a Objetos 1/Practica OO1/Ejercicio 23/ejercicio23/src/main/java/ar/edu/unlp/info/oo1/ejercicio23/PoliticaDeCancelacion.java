package ar.edu.unlp.info.oo1.ejercicio23;


import java.time.LocalDate;

public interface PoliticaDeCancelacion {

	double calcularReembolso(Reserva reserva, LocalDate fechaDeCancelacion);
	
}