package ar.edu.unlp.info.oo1.ejercicio18;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DateLapseTest {
	
	private DateLapse d;
	private LocalDate inicio;
	private LocalDate fin;
	private LocalDate f1;
	private LocalDate f2;
	private LocalDate f3;
	private LocalDate f4;
	private LocalDate f5;

	@BeforeEach
	void setUp() {
		inicio = LocalDate.of(2026, 10, 10);
		fin = LocalDate.of(2026, 10, 20);
		d = new DateLapse(inicio,fin);
		f1 = LocalDate.of(2026, 10, 10);
		f2 = LocalDate.of(2026, 10, 20);
		f3 = LocalDate.of(2026, 10, 9);
		f4 = LocalDate.of(2026, 10, 21);
		f5 = LocalDate.of(2026, 10, 15);
	}
	
	@Test
	void testSizeInDays() {
		assertEquals(10,d.sizeInDays());
	}
	
	@Test
	void testIncludesDate() {
		assertTrue(d.includesDate(f5));
		assertTrue(d.includesDate(f1));
		assertTrue(d.includesDate(f2));
		assertFalse(d.includesDate(f3));
		assertFalse(d.includesDate(f4));
	}
	
}
