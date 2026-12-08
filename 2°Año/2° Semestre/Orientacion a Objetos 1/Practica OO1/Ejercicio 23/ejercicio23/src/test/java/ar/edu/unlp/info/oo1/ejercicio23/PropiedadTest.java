package ar.edu.unlp.info.oo1.ejercicio23;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PropiedadTest {

	private static final LocalDate BASE = LocalDate.of(2030, 1, 10);

	private Propiedad propiedad;
	private Usuario inquilino;
	private Reserva existente;

	private DateLapse lapso(int desde, int hasta) {
		return new FromToDateLapse(BASE.plusDays(desde), BASE.plusDays(hasta));
	}

	@BeforeEach
	void setUp() {
		propiedad = new Propiedad("Calle 7 N 100", "Depto centro", 100, new CancelacionFlexible());
		inquilino = new Usuario("Ana", "Calle 50 N 200", "30111222");
		existente = propiedad.reservar(inquilino, lapso(5, 10)); 
	}

	@Test
	void sinReservasEstaDisponible() {
		Propiedad libre = new Propiedad("Calle 8", "Casa", 50, new CancelacionFlexible());
		assertTrue(libre.estaDisponible(lapso(0, 30)));
	}

	@Test
	void periodoAnteriorEstaDisponible() {
		assertTrue(propiedad.estaDisponible(lapso(0, 3)));
	}

	@Test
	void periodoPosteriorEstaDisponible() {
		assertTrue(propiedad.estaDisponible(lapso(12, 15)));
	}

	@Test
	void borde_terminaElDiaQueEmpiezaLaReservaEstaDisponible() {
		assertTrue(propiedad.estaDisponible(lapso(2, 5)));
	}

	@Test
	void borde_empiezaElDiaQueTerminaLaReservaEstaDisponible() {
		assertTrue(propiedad.estaDisponible(lapso(10, 14)));
	}

	@Test
	void borde_unaNocheDeSuperposicionAlInicioNoEstaDisponible() {
		assertFalse(propiedad.estaDisponible(lapso(2, 6)));
	}

	@Test
	void borde_unaNocheDeSuperposicionAlFinalNoEstaDisponible() {
		assertFalse(propiedad.estaDisponible(lapso(9, 14)));
	}

	@Test
	void periodoSuperpuestoPorElInicioNoEstaDisponible() {
		assertFalse(propiedad.estaDisponible(lapso(3, 7)));
	}

	@Test
	void periodoSuperpuestoPorElFinalNoEstaDisponible() {
		assertFalse(propiedad.estaDisponible(lapso(8, 12)));
	}

	@Test
	void periodoContenidoEnLaReservaNoEstaDisponible() {
		assertFalse(propiedad.estaDisponible(lapso(6, 8)));
	}

	@Test
	void periodoQueContieneLaReservaNoEstaDisponible() {
		assertFalse(propiedad.estaDisponible(lapso(3, 12)));
	}

	@Test
	void periodoIgualAlDeLaReservaNoEstaDisponible() {
		assertFalse(propiedad.estaDisponible(lapso(5, 10)));
	}

	@Test
	void conVariasReservasSoloQuedanLibresLosHuecos() {
		propiedad.reservar(inquilino, lapso(15, 20));
		assertTrue(propiedad.estaDisponible(lapso(10, 15)));
		assertFalse(propiedad.estaDisponible(lapso(12, 16)));
	}

	@Test
	void reservarEnUnPeriodoLibreCreaLaReserva() {
		DateLapse periodo = lapso(20, 23);
		Reserva reserva = propiedad.reservar(inquilino, periodo);
		assertNotNull(reserva);
		assertSame(periodo, reserva.getPeriodo());
		assertSame(inquilino, reserva.getInquilino());
		assertSame(propiedad, reserva.getPropiedad());
		assertEquals(2, propiedad.getReservas().size());
	}

	@Test
	void despuesDeReservarElPeriodoQuedaOcupado() {
		DateLapse periodo = lapso(20, 23);
		propiedad.reservar(inquilino, periodo);
		assertFalse(propiedad.estaDisponible(periodo));
	}

	@Test
	void reservarEnUnPeriodoOcupadoNoCreaLaReserva() {
		assertNull(propiedad.reservar(inquilino, lapso(7, 12)));
		assertEquals(1, propiedad.getReservas().size());
	}

	@Test
	void borde_reservarPegadoAUnaReservaExistenteSePermite() {
		assertNotNull(propiedad.reservar(inquilino, lapso(10, 12)));
		assertNotNull(propiedad.reservar(inquilino, lapso(3, 5)));
	}

	@Test
	void cancelarUnaReservaFuturaLaQuitaYLiberaElPeriodo() {
		assertTrue(propiedad.cancelarReserva(existente));
		assertTrue(propiedad.getReservas().isEmpty());
		assertTrue(propiedad.estaDisponible(lapso(5, 10)));
	}

	@Test
	void cancelarUnaReservaFuturaPermiteReservarDeNuevo() {
		propiedad.cancelarReserva(existente);
		assertNotNull(propiedad.reservar(inquilino, lapso(5, 10)));
	}

	@Test
	void cancelarUnaReservaEnCursoNoHaceNada() {
		LocalDate hoy = LocalDate.now();
		DateLapse enCurso = new FromToDateLapse(hoy.minusDays(2), hoy.plusDays(2));
		Reserva reserva = propiedad.reservar(inquilino, enCurso);
		assertFalse(propiedad.cancelarReserva(reserva));
		assertTrue(propiedad.getReservas().contains(reserva));
		assertFalse(propiedad.estaDisponible(enCurso));
	}

	@Test
	void borde_reservaQueEmpiezaHoyEstaEnCursoYNoSeCancela() {
		LocalDate hoy = LocalDate.now();
		Reserva reserva = propiedad.reservar(inquilino, new FromToDateLapse(hoy, hoy.plusDays(3)));
		assertFalse(propiedad.cancelarReserva(reserva));
	}

	@Test
	void borde_reservaQueTerminaHoyEstaEnCursoYNoSeCancela() {
		LocalDate hoy = LocalDate.now();
		Reserva reserva = propiedad.reservar(inquilino, new FromToDateLapse(hoy.minusDays(3), hoy));
		assertFalse(propiedad.cancelarReserva(reserva));
	}

	@Test
	void borde_reservaQueEmpiezaMañanaSeCancela() {
		LocalDate hoy = LocalDate.now();
		Reserva reserva = propiedad.reservar(inquilino, new FromToDateLapse(hoy.plusDays(1), hoy.plusDays(4)));
		assertTrue(propiedad.cancelarReserva(reserva));
	}

	@Test
	void cancelarUnaReservaQueNoEsDeLaPropiedadNoHaceNada() {
		Propiedad otra = new Propiedad("Calle 9", "Casa", 80, new CancelacionFlexible());
		Reserva ajena = otra.reservar(inquilino, lapso(40, 45));
		assertFalse(propiedad.cancelarReserva(ajena));
		assertEquals(1, propiedad.getReservas().size());
	}
}