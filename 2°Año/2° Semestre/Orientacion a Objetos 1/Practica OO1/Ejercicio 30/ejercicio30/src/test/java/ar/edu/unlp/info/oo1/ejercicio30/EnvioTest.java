package ar.edu.unlp.info.oo1.ejercicio30;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class EnvioTest {

	private static final LocalDate DIA = LocalDate.of(2026, 10, 15);
	private static final double DELTA = 0.001;

	private Envio local(boolean rapida) {
		return new EnvioLocal(DIA, "Calle 1", "Calle 2", 500, rapida);
	}

	private Envio interurbano(double peso, double km) {
		return new EnvioInterurbano(DIA, "La Plata", "Mar del Plata", peso, km);
	}

	private Envio internacional(double peso, boolean rapida) {
		return new EnvioInternacional(DIA, "La Plata", "Madrid", peso, rapida);
	}

	@Test
	void localEstandarCuestaMil() {
		assertEquals(1000, local(false).calcularCosto(), DELTA);
	}

	@Test
	void localRapidoSumaQuinientos() {
		assertEquals(1500, local(true).calcularCosto(), DELTA);
	}

	@Test
	void localNoDependeDelPeso() {
		Envio liviano = new EnvioLocal(DIA, "a", "b", 1, false);
		Envio pesado = new EnvioLocal(DIA, "a", "b", 50000, false);
		assertEquals(liviano.calcularCosto(), pesado.calcularCosto(), DELTA);
	}

	@Test
	void interurbanoDistanciaCortaIntermedia() {
		assertEquals(200, interurbano(10, 50).calcularCosto(), DELTA);
	}

	@Test
	void interurbanoBorde99kmEsCorta() {
		assertEquals(200, interurbano(10, 99).calcularCosto(), DELTA);
	}

	@Test
	void interurbanoBorde100kmEsMedia() {
		assertEquals(250, interurbano(10, 100).calcularCosto(), DELTA);
	}

	@Test
	void interurbanoDistanciaMediaIntermedia() {
		assertEquals(250, interurbano(10, 300).calcularCosto(), DELTA);
	}

	@Test
	void interurbanoBorde500kmEsMedia() {
		assertEquals(250, interurbano(10, 500).calcularCosto(), DELTA);
	}

	@Test
	void interurbanoBorde501kmEsLarga() {
		assertEquals(300, interurbano(10, 501).calcularCosto(), DELTA);
	}

	@Test
	void interurbanoDistanciaLargaIntermedia() {
		assertEquals(300, interurbano(10, 2000).calcularCosto(), DELTA);
	}

	@Test
	void interurbanoSinPesoNoCuesta() {
		assertEquals(0, interurbano(0, 300).calcularCosto(), DELTA);
	}

	@Test
	void internacionalSinPesoCuestaLaBase() {
		assertEquals(5000, internacional(0, false).calcularCosto(), DELTA);
	}

	@Test
	void internacionalLivianoIntermedio() {
		assertEquals(10000, internacional(500, false).calcularCosto(), DELTA);
	}

	@Test
	void internacionalBorde1000gramosUsaTarifaLiviana() {
		assertEquals(15000, internacional(1000, false).calcularCosto(), DELTA);
	}

	@Test
	void internacionalBorde1001gramosUsaTarifaPesada() {
		assertEquals(17012, internacional(1001, false).calcularCosto(), DELTA);
	}

	@Test
	void internacionalPesadoIntermedio() {
		assertEquals(29000, internacional(2000, false).calcularCosto(), DELTA);
	}

	@Test
	void internacionalRapidoSumaOchocientos() {
		assertEquals(15800, internacional(1000, true).calcularCosto(), DELTA);
	}

	@Test
	void internacionalRapidoPesadoSumaOchocientos() {
		assertEquals(17812, internacional(1001, true).calcularCosto(), DELTA);
	}

	@Test
	void despachadoEntreIncluyeLosExtremos() {
		assertTrue(local(false).fueDespachadoEntre(DIA, DIA));
		assertTrue(local(false).fueDespachadoEntre(DIA.minusDays(5), DIA.plusDays(5)));
	}

	@Test
	void despachadoFueraDelPeriodo() {
		assertFalse(local(false).fueDespachadoEntre(DIA.plusDays(1), DIA.plusDays(5)));
		assertFalse(local(false).fueDespachadoEntre(DIA.minusDays(5), DIA.minusDays(1)));
	}
}