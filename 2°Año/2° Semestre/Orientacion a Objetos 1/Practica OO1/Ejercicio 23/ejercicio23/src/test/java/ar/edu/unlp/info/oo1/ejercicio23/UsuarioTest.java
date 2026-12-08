package ar.edu.unlp.info.oo1.ejercicio23;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsuarioTest {

	private static final LocalDate BASE = LocalDate.of(2030, 1, 1);

	private Usuario propietario;
	private Usuario inquilino;
	private Propiedad depto;
	private Propiedad casa;

	private DateLapse lapso(int desde, int hasta) {
		return new FromToDateLapse(BASE.plusDays(desde), BASE.plusDays(hasta));
	}

	@BeforeEach
	void setUp() {
		propietario = new Usuario("Luis", "Calle 1", "20111222");
		inquilino = new Usuario("Ana", "Calle 2", "30111222");
		depto = new Propiedad("Calle 7", "Depto", 100, new CancelacionFlexible());
		casa = new Propiedad("Calle 8", "Casa", 200, new CancelacionFlexible());
		propietario.agregarPropiedad(depto);
		propietario.agregarPropiedad(casa);
	}

	@Test
	void sinReservasLosIngresosSonCero() {
		assertEquals(0, propietario.calcularIngresos(lapso(0, 30)), 0.001);
	}

	@Test
	void sinPropiedadesLosIngresosSonCero() {
		Usuario sinPropiedades = new Usuario("Eva", "Calle 3", "40111222");
		assertEquals(0, sinPropiedades.calcularIngresos(lapso(0, 30)), 0.001);
	}

	@Test
	void ingresosSonElSetentaYCincoPorCientoDeUnaReservaIncluida() {
		depto.reservar(inquilino, lapso(2, 6)); 
		assertEquals(300, propietario.calcularIngresos(lapso(0, 30)), 0.001);
	}

	@Test
	void ingresosSumanLasReservasDeTodasSusPropiedades() {
		depto.reservar(inquilino, lapso(2, 6));  
		casa.reservar(inquilino, lapso(10, 12)); 
		assertEquals(600, propietario.calcularIngresos(lapso(0, 30)), 0.001);
	}

	@Test
	void reservasFueraDelPeriodoNoCuentan() {
		depto.reservar(inquilino, lapso(40, 44));
		assertEquals(0, propietario.calcularIngresos(lapso(0, 30)), 0.001);
	}

	@Test
	void reservaParcialmenteIncluidaNoCuenta() {
		depto.reservar(inquilino, lapso(28, 33));
		assertEquals(0, propietario.calcularIngresos(lapso(0, 30)), 0.001);
	}

	@Test
	void borde_reservaIgualAlPeriodoCuenta() {
		depto.reservar(inquilino, lapso(0, 30)); 
		assertEquals(2250, propietario.calcularIngresos(lapso(0, 30)), 0.001);
	}

	@Test
	void reservasDeOtroPropietarioNoCuentan() {
		Propiedad ajena = new Propiedad("Calle 9", "Ajena", 100, new CancelacionFlexible());
		ajena.reservar(inquilino, lapso(2, 6));
		assertEquals(0, propietario.calcularIngresos(lapso(0, 30)), 0.001);
	}
}