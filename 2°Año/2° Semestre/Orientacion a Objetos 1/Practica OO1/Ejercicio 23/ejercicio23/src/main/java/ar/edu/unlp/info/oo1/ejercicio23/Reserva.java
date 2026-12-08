package ar.edu.unlp.info.oo1.ejercicio23;

import java.time.LocalDate;

public class Reserva {

	private Propiedad propiedad;
	private Usuario inquilino;
	private DateLapse periodo;

	public Reserva(Propiedad propiedad, Usuario inquilino, DateLapse periodo) {
		this.propiedad = propiedad;
		this.inquilino = inquilino;
		this.periodo = periodo;
	}

	public Propiedad getPropiedad() {
		return this.propiedad;
	}

	public Usuario getInquilino() {
		return this.inquilino;
	}

	public DateLapse getPeriodo() {
		return this.periodo;
	}

	public double calcularPrecio() {
		return this.periodo.sizeInDays() * this.propiedad.getPrecioPorNoche();
	}

	public boolean estaEnCurso() {
		return this.periodo.includesDate(LocalDate.now());
	}

	public boolean estaIncluidaEn(DateLapse otroPeriodo) {
		return otroPeriodo.includesDate(this.periodo.getFrom())  && otroPeriodo.includesDate(this.periodo.getTo());
	}
}