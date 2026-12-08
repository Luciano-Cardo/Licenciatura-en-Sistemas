package ar.edu.unlp.info.oo1.ejercicio23;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ReservaTest {

	private static final LocalDate BASE = LocalDate.of(2030, 1, 10);

	private Propiedad propiedad;
	private Usuario inquilino;

	@BeforeEach
	void setUp() {
		propiedad = new Propiedad("Calle 7 N 100", "Depto centro", 100, new CancelacionFlexible());
		inquilino = new Usuario("Ana", "Calle 50 N 200", "30111222");
	}

	@Test
	void precioDeUnaNocheEsElPrecioPorNoche() {
		Reserva r = new Reserva(propiedad, inquilino, new FromToDateLapse(BASE, BASE.plusDays(1)));
		assertEquals(100, r.calcularPrecio(), 0.001);
	}

	@Test
	void precioDeVariasNochesEsNochesPorPrecio() {
		Reserva r = new Reserva(propiedad, inquilino, new FromToDateLapse(BASE, BASE.plusDays(5)));
		assertEquals(500, r.calcularPrecio(), 0.001);
	}

	@Test
	void precioDeUnaPropiedadGratisEsCero() {
		Propiedad gratis = new Propiedad("Calle 1", "Casa", 0, new CancelacionFlexible());
		Reserva r = new Reserva(gratis, inquilino, new FromToDateLapse(BASE, BASE.plusDays(5)));
		assertEquals(0, r.calcularPrecio(), 0.001);
	}
}