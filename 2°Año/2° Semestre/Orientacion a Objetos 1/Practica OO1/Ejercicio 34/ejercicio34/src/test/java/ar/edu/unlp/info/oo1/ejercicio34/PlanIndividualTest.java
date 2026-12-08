package ar.edu.unlp.info.oo1.ejercicio34;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlanIndividualTest {

	private static final double DELTA = 0.001;

	private PlanIndividual plan;

	@BeforeEach
	void setUp() {
		plan = new PlanIndividual(100);
	}

	@Test
	void elLimiteDeIPsEsUna() {
		assertEquals(1, plan.getLimiteDeIPs());
	}

	@Test
	void precioBaseEsVeintePorMinuto() {
		assertEquals(2000, plan.calcularPrecioBase(), DELTA);
		assertEquals(0, new PlanIndividual(0).calcularPrecioBase(), DELTA);
	}

	@Test
	void sinIPsNoHayPenalizacion() {
		assertEquals(0, plan.calcularPenalizacion(0, 0), DELTA);
	}

	@Test
	void borde_unaIPNoPenaliza() {
		assertEquals(0, plan.calcularPenalizacion(1, 0), DELTA);
	}

	@Test
	void borde_dosIPsPenalizanTrescientos() {
		assertEquals(300, plan.calcularPenalizacion(2, 0), DELTA);
	}

	@Test
	void variasIPsAdicionalesSeAcumulan() {
		assertEquals(900, plan.calcularPenalizacion(4, 0), DELTA);
	}

	@Test
	void laAntiguedadNoInfluyeEnLaPenalizacion() {
		assertEquals(300, plan.calcularPenalizacion(2, 0), DELTA);
		assertEquals(300, plan.calcularPenalizacion(2, 11), DELTA);
		assertEquals(300, plan.calcularPenalizacion(2, 30), DELTA);
	}
}