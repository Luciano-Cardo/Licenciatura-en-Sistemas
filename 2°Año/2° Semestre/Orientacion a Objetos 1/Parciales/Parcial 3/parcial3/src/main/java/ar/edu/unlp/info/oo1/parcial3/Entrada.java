package ar.edu.unlp.info.oo1.parcial3;

import java.time.LocalDate;

public class Entrada {
	
	private double precioPagado;
	private LocalDate fechaCompra;
	private LocalDate fechaEvento;
	private TipoDevolucion tipoDevolucion;
	
	public double getPrecioPagado() {
		return this.precioPagado;
	}
	
	public LocalDate getFechaCompra() {
		return this.fechaCompra;
	}
	
	public LocalDate getFechaEvento() {
		return this.fechaEvento;
	}
	
	public Entrada(double precioPagado, LocalDate fechaCompra, LocalDate fechaEvento, TipoDevolucion tipoDevolucion) {
		this.precioPagado = precioPagado;
		this.fechaCompra = fechaCompra;
		this.fechaEvento = fechaEvento;
		this.tipoDevolucion = tipoDevolucion;
	}
	
	public double calcularReembolso(LocalDate fechaCancelacion) {
		return tipoDevolucion.calcularReembolso(this,fechaCancelacion);
	}
	
	public void cambiarTipoDevolucion(TipoDevolucion tipoDevolucion) {
		this.tipoDevolucion = tipoDevolucion;
	}
	
}
