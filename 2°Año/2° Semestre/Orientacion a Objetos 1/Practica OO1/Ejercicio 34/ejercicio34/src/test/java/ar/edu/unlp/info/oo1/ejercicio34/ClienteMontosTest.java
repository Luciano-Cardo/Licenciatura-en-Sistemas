package ar.edu.unlp.info.oo1.ejercicio34;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class ClienteMontosTest {

	private static final double DELTA = 0.001;
	private static final LocalDate INICIO = LocalDate.of(2026, 3, 1);
	private static final LocalDate FIN = LocalDate.of(2026, 3, 31);
	private static final LocalDate ENMEDIO = LocalDate.of(2026, 3, 15);

	@Test
	void videoSeCobraDiezPorMinutoDeDuracionReal() {
		ReproduccionDeVideo video = new ReproduccionDeVideo(ENMEDIO, "1.1.1.1", 60, 10);
		assertEquals(50, video.duracionReal());
		assertEquals(500, video.calcularMonto(), DELTA);
	}

	@Test
	void itemCalculaSuPrecioFinal() {
		assertEquals(2000, new ItemDeJuego("daño aumentado", 2, 1000).precioFinal(), DELTA);
	}

	@Test
	void borde_sesionDe360MinutosNoCobraItems() {
		SesionDeJuego sesion = new SesionDeJuego(ENMEDIO, "1.1.1.1", 360);
		sesion.agregarItem(new ItemDeJuego("escudo", 2, 1000));
		assertEquals(0, sesion.calcularMonto(), DELTA);
	}

	@Test
	void borde_sesionDe361MinutosCobraItems() {
		SesionDeJuego sesion = new SesionDeJuego(ENMEDIO, "1.1.1.1", 361);
		sesion.agregarItem(new ItemDeJuego("escudo", 2, 1000));
		sesion.agregarItem(new ItemDeJuego("espada", 1, 500));
		assertEquals(2500, sesion.calcularMonto(), DELTA);
	}

	@Test
	void montoPorActividadesSoloSumaLasDelIntervalo() {
		Cliente cliente = new Cliente("Ana", LocalDate.of(2025, 1, 1), new PlanIndividual(100));
		cliente.registrarActividad(new ReproduccionDeVideo(ENMEDIO, "1.1.1.1", 60, 10));
		cliente.registrarActividad(new ReproduccionDeVideo(FIN.plusDays(1), "1.1.1.1", 60, 10));
		assertEquals(500, cliente.calcularMontoPorActividades(INICIO, FIN), DELTA);
	}

	@Test
	void montoTotalSumaPlanActividadesYPenalizacion() {
		Cliente cliente = new Cliente("Ana", LocalDate.of(2025, 1, 1), new PlanIndividual(100));
		cliente.registrarActividad(new ReproduccionDeVideo(ENMEDIO, "1.1.1.1", 60, 10));
		SesionDeJuego sesion = new SesionDeJuego(ENMEDIO, "2.2.2.2", 400);
		sesion.agregarItem(new ItemDeJuego("escudo", 2, 1000));
		cliente.registrarActividad(sesion);
		assertEquals(2000 + (500 + 2000) + 300, cliente.calcularMontoTotal(INICIO, FIN), DELTA);
	}

	@Test
	void instanciacionDelEnunciado() {
		Cliente cliente = new Cliente("Eva", LocalDate.of(2024, 5, 10), new PlanGrupal(6));
		cliente.registrarActividad(new ReproduccionDeVideo(LocalDate.of(2026, 3, 2), "192.168.0.1", 90, 15));
		SesionDeJuego sesion = new SesionDeJuego(LocalDate.of(2026, 3, 3), "192.168.0.2", 400);
		sesion.agregarItem(new ItemDeJuego("daño aumentado", 2, 1000));
		cliente.registrarActividad(sesion);
		assertEquals(4800 + 750 + 2000, cliente.calcularMontoTotal(INICIO, FIN), DELTA);
		cliente.cambiarPlan(new PlanIndividual(120));
		assertEquals(2400 + 750 + 2000 + 300, cliente.calcularMontoTotal(INICIO, FIN), DELTA);
	}
}