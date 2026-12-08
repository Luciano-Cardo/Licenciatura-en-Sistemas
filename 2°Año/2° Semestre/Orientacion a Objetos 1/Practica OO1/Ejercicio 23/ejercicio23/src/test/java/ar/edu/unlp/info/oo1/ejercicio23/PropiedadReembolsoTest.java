package ar.edu.unlp.info.oo1.ejercicio23;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PropiedadReembolsoTest {

	private static final LocalDate INICIO = LocalDate.of(2030, 3, 20);

	private Propiedad propiedad;
	private Reserva reserva; 

	@BeforeEach
	void setUp() {
		propiedad = new Propiedad("Calle 7", "Depto", 100, new CancelacionModerada());
		Usuario inquilino = new Usuario("Ana", "Calle 50", "30111222");
		reserva = propiedad.reservar(inquilino, new FromToDateLapse(INICIO, INICIO.plusDays(5)));
	}

	@Test
	void usaLaPoliticaConLaQueFueCreada() {
		assertEquals(250, propiedad.calcularReembolso(reserva, INICIO.minusDays(4)), 0.001);
	}

	@Test
	void cambiarLaPoliticaCambiaElReembolso() {
		propiedad.setPoliticaDeCancelacion(new CancelacionEstricta());
		assertEquals(0, propiedad.calcularReembolso(reserva, INICIO.minusDays(30)), 0.001);
		propiedad.setPoliticaDeCancelacion(new CancelacionFlexible());
		assertEquals(500, propiedad.calcularReembolso(reserva, INICIO.minusDays(1)), 0.001);
	}

	@Test
	void laPoliticaNuevaAlcanzaALasReservasYaExistentes() {
		assertEquals(500, propiedad.calcularReembolso(reserva, INICIO.minusDays(10)), 0.001);
		propiedad.setPoliticaDeCancelacion(new CancelacionEstricta());
		assertEquals(0, propiedad.calcularReembolso(reserva, INICIO.minusDays(10)), 0.001);
	}

	@Test
	void borde_cancelarElDiaDelInicioNoReembolsaAunqueSeaFlexible() {
		propiedad.setPoliticaDeCancelacion(new CancelacionFlexible());
		assertEquals(0, propiedad.calcularReembolso(reserva, INICIO), 0.001);
	}

	@Test
	void cancelarDespuesDelInicioNoReembolsa() {
		propiedad.setPoliticaDeCancelacion(new CancelacionFlexible());
		assertEquals(0, propiedad.calcularReembolso(reserva, INICIO.plusDays(1)), 0.001);
	}

	@Test
	void borde_cancelarElDiaAnteriorAlInicioConFlexibleReembolsaTodo() {
		propiedad.setPoliticaDeCancelacion(new CancelacionFlexible());
		assertEquals(500, propiedad.calcularReembolso(reserva, INICIO.minusDays(1)), 0.001);
	}
}