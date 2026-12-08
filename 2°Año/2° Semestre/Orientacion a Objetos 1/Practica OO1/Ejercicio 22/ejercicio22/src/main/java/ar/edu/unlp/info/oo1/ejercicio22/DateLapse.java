package ar.edu.unlp.info.oo1.ejercicio22;

import java.time.LocalDate;

public interface DateLapse {

	LocalDate getFrom();

	LocalDate getTo();

	int sizeInDays();

	boolean includesDate(LocalDate other);

	boolean overlaps(DateLapse anotherDateLapse);
}
