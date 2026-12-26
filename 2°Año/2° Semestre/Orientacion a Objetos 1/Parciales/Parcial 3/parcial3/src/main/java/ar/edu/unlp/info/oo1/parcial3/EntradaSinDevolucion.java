package ar.edu.unlp.info.oo1.parcial3;

import java.time.LocalDate;

public class EntradaSinDevolucion implements TipoDevolucion{
	
	public EntradaSinDevolucion() {
	}
	
	@Override
	public double calcularReembolso(Entrada entrada,LocalDate fechaCancelacion) {
		return 0.0;
	}
	
}
