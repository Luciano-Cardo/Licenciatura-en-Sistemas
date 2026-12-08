package ar.edu.unlp.objetos.uno.ejercicio35;

import java.time.LocalDate;

public class AlquilerAuto extends Servicio{
	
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
	
	public double getCostoPorKm() {
		return this.costoPorKm;
	}
	
	public double getKilometrosRecorridos() {
		return this.kilometrosRecorridos;
	}
	
	public double getCostoDiarioSeguro() {
		return this.costoDiarioSeguro;
	}
	
	public String getTipoVehiculo() {
		return this.tipoVehiculo;
	}
	
	@Override
	public double calcularPrecio() {
		return (this.costoPorKm * this.kilometrosRecorridos) + (this.costoDiarioSeguro + this.calcularDias());
	}
	
}
