package ar.edu.unlp.info.oo1.parcial1;

import java.time.LocalDate;

public class AlquilerEstadia extends Alquiler{

	private String destino;
	private double costoPorDia;
	private int cantidadPersonas;
	
	public AlquilerEstadia(LocalDate fechaInicio, LocalDate fechaFin, String destino, double costoPorDia, int cantidadPersonas) {
		super(fechaInicio,fechaFin);
		this.destino = destino;
		this.costoPorDia = costoPorDia;
		this.cantidadPersonas = cantidadPersonas;
	}
	
	@Override
	public double calcularCosto() {
		return this.calcularDias() * this.costoPorDia * this.cantidadPersonas;
	}
	
}
