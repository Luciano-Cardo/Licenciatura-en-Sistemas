package ar.edu.unlp.info.oo1.ejercicio34;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClientePenalizacionTest {

	private static final double DELTA = 0.001;
	private static final LocalDate INICIO = LocalDate.of(2026, 3, 1);
	private static final LocalDate FIN = LocalDate.of(2026, 3, 31);
	private static final LocalDate ENMEDIO = LocalDate.of(2026, 3, 15);

	private Cliente individual;
	private Cliente grupal;

	@BeforeEach
	void setUp() {
		individual = new Cliente("Ana", LocalDate.of(2025, 1, 1), new PlanIndividual(100));
		grupal = new Cliente("Beto", LocalDate.of(2025, 1, 1), new PlanGrupal(2));
	}

	private Actividad video(LocalDate fecha, String ip) {
		return new ReproduccionDeVideo(fecha, ip, 60, 10);
	}

	private Actividad juego(LocalDate fecha, String ip) {
		return new SesionDeJuego(fecha, ip, 30);
	}

	@Test
	void sinActividadesNoHayPenalizacion() {
		assertEquals(0, individual.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
		assertEquals(0, grupal.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void individualConUnaIPNoPenaliza() {
		individual.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		assertEquals(0, individual.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void individualConDosIPsPenalizaTrescientos() {
		individual.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		individual.registrarActividad(juego(ENMEDIO, "2.2.2.2"));
		assertEquals(300, individual.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void individualConTresIPsPenalizaSeiscientos() {
		individual.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		individual.registrarActividad(video(ENMEDIO, "2.2.2.2"));
		individual.registrarActividad(juego(ENMEDIO, "3.3.3.3"));
		assertEquals(600, individual.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void laMismaIPEnVariasActividadesSeCuentaUnaVez() {
		individual.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		individual.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		individual.registrarActividad(juego(ENMEDIO, "1.1.1.1"));
		assertEquals(0, individual.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void grupalEnElLimiteNoPenaliza() {
		grupal.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		grupal.registrarActividad(video(ENMEDIO, "2.2.2.2"));
		assertEquals(0, grupal.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void grupalUnaIPPorEncimaDelLimitePenalizaQuinientos() {
		grupal.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		grupal.registrarActividad(video(ENMEDIO, "2.2.2.2"));
		grupal.registrarActividad(juego(ENMEDIO, "3.3.3.3"));
		assertEquals(500, grupal.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void soloSeCuentanLasActividadesDelIntervalo() {
		individual.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		individual.registrarActividad(video(INICIO.minusDays(1), "2.2.2.2"));
		individual.registrarActividad(video(FIN.plusDays(1), "3.3.3.3"));
		assertEquals(0, individual.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void borde_actividadesEnLosExtremosDelIntervaloSeCuentan() {
		individual.registrarActividad(video(INICIO, "1.1.1.1"));
		individual.registrarActividad(video(FIN, "2.2.2.2"));
		assertEquals(300, individual.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void borde_clienteGrupalConDiezAñosDeAntiguedadPenaliza() {
		Cliente cliente = new Cliente("Carla", LocalDate.of(2016, 3, 31), new PlanGrupal(1));
		cliente.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		cliente.registrarActividad(video(ENMEDIO, "2.2.2.2"));
		assertEquals(10, cliente.antiguedadEnAños(FIN));
		assertEquals(500, cliente.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void borde_clienteGrupalConOnceAñosDeAntiguedadNoPenaliza() {
		Cliente cliente = new Cliente("Carla", LocalDate.of(2015, 3, 31), new PlanGrupal(1));
		cliente.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		cliente.registrarActividad(video(ENMEDIO, "2.2.2.2"));
		assertEquals(11, cliente.antiguedadEnAños(FIN));
		assertEquals(0, cliente.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void laAntiguedadNoExoneraAlPlanIndividual() {
		Cliente cliente = new Cliente("Dani", LocalDate.of(2000, 1, 1), new PlanIndividual(10));
		cliente.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		cliente.registrarActividad(video(ENMEDIO, "2.2.2.2"));
		assertEquals(300, cliente.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}

	@Test
	void antiguedadSeCalculaHastaLaFechaIndicada() {
		assertEquals(0, individual.antiguedadEnAños(LocalDate.of(2025, 12, 31)));
		assertEquals(1, individual.antiguedadEnAños(LocalDate.of(2026, 1, 1)));
	}

	@Test
	void alCambiarDePlanSeAplicaLaPenalizacionDelNuevoPlan() {
		grupal.registrarActividad(video(ENMEDIO, "1.1.1.1"));
		grupal.registrarActividad(video(ENMEDIO, "2.2.2.2"));
		assertEquals(0, grupal.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
		grupal.cambiarPlan(new PlanIndividual(50));
		assertEquals(300, grupal.calcularMontoPorPenalizacion(INICIO, FIN), DELTA);
	}
}