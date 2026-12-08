package ar.edu.unlp.info.oo1.ejercicio23;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Propiedad {

	private String direccion;
	private String nombre;
	private double precioPorNoche;
	private List<Reserva> reservas;
	private PoliticaDeCancelacion politicaDeCancelacion;

	public Propiedad(String direccion, String nombre, double precioPorNoche,
			PoliticaDeCancelacion politicaDeCancelacion) {
		this.direccion = direccion;
		this.nombre = nombre;
		this.precioPorNoche = precioPorNoche;
		this.reservas = new ArrayList<Reserva>();
		this.politicaDeCancelacion = politicaDeCancelacion;
	}

	public String getDireccion() {
		return this.direccion;
	}

	public String getNombre() {
		return this.nombre;
	}

	public double getPrecioPorNoche() {
		return this.precioPorNoche;
	}

	public PoliticaDeCancelacion getPoliticaDeCancelacion() {
		return this.politicaDeCancelacion;
	}

	public void setPoliticaDeCancelacion(PoliticaDeCancelacion politicaDeCancelacion) {
		this.politicaDeCancelacion = politicaDeCancelacion;
	}

	public List<Reserva> getReservas() {
		return new ArrayList<Reserva>(this.reservas);
	}

	public boolean estaDisponible(DateLapse periodo) {
		return this.reservas.stream()
				.noneMatch(reserva -> reserva.getPeriodo().overlaps(periodo));
	}

	public Reserva reservar(Usuario inquilino, DateLapse periodo) {
		if (!this.estaDisponible(periodo)) {
			return null;
		}
		Reserva reserva = new Reserva(this, inquilino, periodo);
		this.reservas.add(reserva);
		return reserva;
	}

	public boolean cancelarReserva(Reserva reserva) {
		if (!this.reservas.contains(reserva) || reserva.estaEnCurso()) {
			return false;
		}
		this.reservas.remove(reserva);
		return true;
	}

	public double calcularReembolso(Reserva reserva, LocalDate fechaDeCancelacion) {
		if (!fechaDeCancelacion.isBefore(reserva.getPeriodo().getFrom())) {
			return 0;
		}
		return this.politicaDeCancelacion.calcularReembolso(reserva, fechaDeCancelacion);
	}

	public double calcularPrecioDeReservasEn(DateLapse periodo) {
		return this.reservas.stream().filter(reserva -> reserva.estaIncluidaEn(periodo)).mapToDouble(reserva -> reserva.calcularPrecio()).sum();
	}
}