package ar.edu.unlp.info.oo1.parcial3;

import java.time.LocalDate;

public interface TipoDevolucion {

	public double calcularReembolso(Entrada entrada, LocalDate fechaCancelacion);
	
}
