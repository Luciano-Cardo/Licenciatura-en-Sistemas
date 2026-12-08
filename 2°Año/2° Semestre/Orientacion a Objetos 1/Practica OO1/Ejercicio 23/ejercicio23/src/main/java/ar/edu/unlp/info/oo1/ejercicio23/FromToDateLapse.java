package ar.edu.unlp.info.oo1.ejercicio23;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FromToDateLapse implements DateLapse {

	private LocalDate from;
	private LocalDate to;

	public FromToDateLapse(LocalDate from, LocalDate to) {
		this.from = from;
		this.to = to;
	}

	public LocalDate getFrom() {
		return this.from;
	}

	public LocalDate getTo() {
		return this.to;
	}

	public int sizeInDays() {
		return (int) ChronoUnit.DAYS.between(this.from, this.to);
	}

	public boolean includesDate(LocalDate other) {
		return !other.isBefore(this.from) && !other.isAfter(this.to);
	}

	public boolean overlaps(DateLapse anotherDateLapse) {
		return this.from.isBefore(anotherDateLapse.getTo()) && anotherDateLapse.getFrom().isBefore(this.to);
	}
}
