package ar.edu.unlp.info.oo1.ejercicio30;

import java.time.LocalDate;

public abstract class Envio {

	private LocalDate fechaDeDespacho;
	private String direccionOrigen;
	private String direccionDestino;
	private double pesoEnGramos;

	public Envio(LocalDate fechaDeDespacho, String direccionOrigen, String direccionDestino, double pesoEnGramos) {
		this.fechaDeDespacho = fechaDeDespacho;
		this.direccionOrigen = direccionOrigen;
		this.direccionDestino = direccionDestino;
		this.pesoEnGramos = pesoEnGramos;
	}

	public LocalDate getFechaDeDespacho() {
		return this.fechaDeDespacho;
	}

	public String getDireccionOrigen() {
		return this.direccionOrigen;
	}

	public String getDireccionDestino() {
		return this.direccionDestino;
	}

	public double getPesoEnGramos() {
		return this.pesoEnGramos;
	}

	public boolean fueDespachadoEntre(LocalDate inicio, LocalDate fin) {
		return !this.fechaDeDespacho.isBefore(inicio) && !this.fechaDeDespacho.isAfter(fin);
	}

	public abstract double calcularCosto();
}