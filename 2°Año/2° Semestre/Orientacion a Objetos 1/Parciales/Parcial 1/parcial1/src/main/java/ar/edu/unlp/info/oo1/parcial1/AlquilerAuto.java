package ar.edu.unlp.info.oo1.parcial1;

import java.time.LocalDate;

public class AlquilerAuto extends Alquiler{
	
	private double costoPorKm;
	private double kilometrosRecorridos;
	private double costoDiarioSeguro;
	private String tipoVehiculo;
	
	public AlquilerAuto(LocalDate fechaInicio, LocalDate fechaFin, double costoPorKm, double kilometrosRecorridos, double costoDiarioSeguro, String tipoVehiculo) {
		super(fechaInicio,fechaFin);
		this.costoPorKm = costoPorKm;
		this.kilometrosRecorridos = kilometrosRecorridos;
		this.costoDiarioSeguro = costoDiarioSeguro;
		this.tipoVehiculo = tipoVehiculo;
	}
	
	@Override
	public double calcularCosto() {
		return (this.costoPorKm * this.kilometrosRecorridos) + (this.costoDiarioSeguro * this.calcularDias());
	}
	
}
