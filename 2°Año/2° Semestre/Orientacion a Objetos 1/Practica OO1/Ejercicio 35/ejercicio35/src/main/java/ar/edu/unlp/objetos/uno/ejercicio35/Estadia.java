package ar.edu.unlp.objetos.uno.ejercicio35;

import java.time.LocalDate;

public class Estadia extends Servicio{
	
	private String destino;
	private double costoPorDia;
	private int cantidadPersonas;
	
	public Estadia(LocalDate fechaInicio, LocalDate fechaFin, String destino, double costoPorDia, int cantidadPersonas) {
		super(fechaInicio,fechaFin);
		this.destino = destino;
		this.costoPorDia = costoPorDia;
		this.cantidadPersonas = cantidadPersonas;
	}
	
	public String getDestino() {
		return this.destino;
	}
	
	public double getCostoPorDia() {
		return this.costoPorDia;
	}
	
	public int getCantidadPersonas() {
		return this.cantidadPersonas;
	}
	
	@Override
	public double calcularPrecio() {
		return this.calcularDias() * this.costoPorDia * this.cantidadPersonas;
	}
	
}
