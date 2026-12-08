package ar.edu.unlp.info.oo1.ejercicio34;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlanGrupalTest {

	private static final double DELTA = 0.001;

	private PlanGrupal plan;

	@BeforeEach
	void setUp() {
		plan = new PlanGrupal(6);
	}

	@Test
	void precioBaseEsOchocientosPorIP() {
		assertEquals(4800, plan.calcularPrecioBase(), DELTA);
	}

	@Test
	void sinIPsNoHayPenalizacion() {
		assertEquals(0, plan.calcularPenalizacion(0, 0), DELTA);
	}

	@Test
	void debajoDelLimiteNoPenaliza() {
		assertEquals(0, plan.calcularPenalizacion(5, 0), DELTA);
	}

	@Test
	void borde_exactamenteElLimiteNoPenaliza() {
		assertEquals(0, plan.calcularPenalizacion(6, 0), DELTA);
	}

	@Test
	void borde_unaIPPorEncimaDelLimitePenalizaQuinientos() {
		assertEquals(500, plan.calcularPenalizacion(7, 0), DELTA);
	}

	@Test
	void variasIPsAdicionalesSeAcumulan() {
		assertEquals(1500, plan.calcularPenalizacion(9, 0), DELTA);
	}

	@Test
	void borde_antiguedadDeDiezAñosTodaviaPenaliza() {
		assertEquals(500, plan.calcularPenalizacion(7, 10), DELTA);
	}

	@Test
	void borde_antiguedadDeOnceAñosNoPenaliza() {
		assertEquals(0, plan.calcularPenalizacion(7, 11), DELTA);
	}

	@Test
	void antiguedadMuyAltaNoPenaliza() {
		assertEquals(0, plan.calcularPenalizacion(20, 40), DELTA);
	}

	@Test
	void antiguedadNuevaConLimiteDeUnaIP() {
		assertEquals(500, new PlanGrupal(1).calcularPenalizacion(2, 0), DELTA);
	}
}