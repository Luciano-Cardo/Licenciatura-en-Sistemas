package ar.edu.unlp.info.oo1.ejercicio23;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PoliticasDeCancelacionTest {

	private static final LocalDate INICIO = LocalDate.of(2030, 3, 20);

	private Reserva reserva; 

	@BeforeEach
	void setUp() {
		Propiedad propiedad = new Propiedad("Calle 7", "Depto", 100, new CancelacionFlexible());
		Usuario inquilino = new Usuario("Ana", "Calle 50", "30111222");
		reserva = propiedad.reservar(inquilino, new FromToDateLapse(INICIO, INICIO.plusDays(5)));
	}

	private double reembolso(PoliticaDeCancelacion politica, int diasAntesDelInicio) {
		return politica.calcularReembolso(reserva, INICIO.minusDays(diasAntesDelInicio));
	}


	@Test
	void flexibleReembolsaTodoConMuchaAnticipacion() {
		assertEquals(500, reembolso(new CancelacionFlexible(), 30), 0.001);
	}

	@Test
	void flexibleReembolsaTodoUnDiaAntes() {
		assertEquals(500, reembolso(new CancelacionFlexible(), 1), 0.001);
	}

	@Test
	void moderadaReembolsaTodoConMuchaAnticipacion() {
		assertEquals(500, reembolso(new CancelacionModerada(), 30), 0.001);
	}

	@Test
	void moderadaBorde_8DiasAntesReembolsaTodo() {
		assertEquals(500, reembolso(new CancelacionModerada(), 8), 0.001);
	}

	@Test
	void moderadaBorde_7DiasAntesReembolsaTodo() {
		assertEquals(500, reembolso(new CancelacionModerada(), 7), 0.001);
	}

	@Test
	void moderadaBorde_6DiasAntesReembolsaLaMitad() {
		assertEquals(250, reembolso(new CancelacionModerada(), 6), 0.001);
	}

	@Test
	void moderadaReembolsaLaMitadEntre2Y6Dias() {
		assertEquals(250, reembolso(new CancelacionModerada(), 4), 0.001);
	}

	@Test
	void moderadaBorde_2DiasAntesReembolsaLaMitad() {
		assertEquals(250, reembolso(new CancelacionModerada(), 2), 0.001);
	}

	@Test
	void moderadaBorde_1DiaAntesNoReembolsa() {
		assertEquals(0, reembolso(new CancelacionModerada(), 1), 0.001);
	}

	@Test
	void moderadaElDiaDelInicioNoReembolsa() {
		assertEquals(0, reembolso(new CancelacionModerada(), 0), 0.001);
	}

	@Test
	void estrictaNoReembolsaConMuchaAnticipacion() {
		assertEquals(0, reembolso(new CancelacionEstricta(), 30), 0.001);
	}

	@Test
	void estrictaNoReembolsaUnDiaAntes() {
		assertEquals(0, reembolso(new CancelacionEstricta(), 1), 0.001);
	}
}