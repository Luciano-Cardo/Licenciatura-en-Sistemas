package ar.edu.unlp.objetos.uno.ejercicio19;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateLapse {
	
	private LocalDate from;
	private int sizeInDays;
	
	public DateLapse(LocalDate from, LocalDate to) {
		this.from = from;
		this.sizeInDays = (int) ChronoUnit.DAYS.between(from, to);
	}
	
	public DateLapse(LocalDate from, int sizeInDays) {
		this.from = from;
		this.sizeInDays = sizeInDays;
	}
	
	public LocalDate getTo() {
		return this.from.plusDays(this.sizeInDays);
	}
	
	public int getSizeInDays() {
		return this.sizeInDays;
	}
	
	public boolean includesDate (LocalDate other) {
		return (!other.isBefore(this.from)) && (!other.isAfter(this.getTo()));
	}
	
}
