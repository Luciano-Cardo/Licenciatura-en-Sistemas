package ar.edu.unlp.info.oo1.ejercicio34;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class ActividadTest {

	private static final LocalDate INICIO = LocalDate.of(2026, 3, 1);
	private static final LocalDate FIN = LocalDate.of(2026, 3, 31);

	private Actividad actividadEl(LocalDate fecha) {
		return new ReproduccionDeVideo(fecha, "10.0.0.1", 60, 10);
	}

	@Test
	void guardaLaDireccionIP() {
		assertEquals("10.0.0.1", actividadEl(INICIO).getDireccionIP());
	}

	@Test
	void borde_enElDiaDeInicioEstaEnElIntervalo() {
		assertTrue(actividadEl(INICIO).fueRealizadaEntre(INICIO, FIN));
	}

	@Test
	void borde_enElDiaDeFinEstaEnElIntervalo() {
		assertTrue(actividadEl(FIN).fueRealizadaEntre(INICIO, FIN));
	}

	@Test
	void enElMedioDelIntervaloEstaEnElIntervalo() {
		assertTrue(actividadEl(LocalDate.of(2026, 3, 15)).fueRealizadaEntre(INICIO, FIN));
	}

	@Test
	void borde_unDiaAntesDelInicioNoEstaEnElIntervalo() {
		assertFalse(actividadEl(INICIO.minusDays(1)).fueRealizadaEntre(INICIO, FIN));
	}

	@Test
	void borde_unDiaDespuesDelFinNoEstaEnElIntervalo() {
		assertFalse(actividadEl(FIN.plusDays(1)).fueRealizadaEntre(INICIO, FIN));
	}

	@Test
	void intervaloDeUnSoloDia() {
		assertTrue(actividadEl(INICIO).fueRealizadaEntre(INICIO, INICIO));
	}
}