package ar.edu.unlp.info.oo1.ejercicio30;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClienteTest {

	private static final double DELTA = 0.001;
	private static final LocalDate INICIO = LocalDate.of(2026, 10, 1);
	private static final LocalDate FIN = LocalDate.of(2026, 10, 31);

	private PersonaFisica persona;
	private ClienteCorporativo empresa;

	@BeforeEach
	void setUp() {
		persona = new PersonaFisica("Ana", "Calle 7", "30111222");
		empresa = new ClienteCorporativo("Acme SA", "Calle 50", "30-12345678-9");
	}

	private Envio localEn(LocalDate fecha) {
		return new EnvioLocal(fecha, "a", "b", 100, false);
	}

	@Test
	void sinEnviosNoPagaNada() {
		assertEquals(0, persona.calcularMontoAPagar(INICIO, FIN), DELTA);
		assertEquals(0, empresa.calcularMontoAPagar(INICIO, FIN), DELTA);
	}

	@Test
	void agregarEnvioLoRegistra() {
		persona.agregarEnvio(localEn(INICIO));
		assertEquals(1, persona.getEnvios().size());
	}

	@Test
	void corporativoPagaElCostoCompleto() {
		empresa.agregarEnvio(localEn(LocalDate.of(2026, 10, 10)));
		assertEquals(1000, empresa.calcularMontoAPagar(INICIO, FIN), DELTA);
	}

	@Test
	void personaFisicaTieneDiezPorCientoDeDescuento() {
		persona.agregarEnvio(localEn(LocalDate.of(2026, 10, 10)));
		assertEquals(900, persona.calcularMontoAPagar(INICIO, FIN), DELTA);
	}

	@Test
	void sumaEnviosDeDistintosTipos() {
		empresa.agregarEnvio(new EnvioLocal(LocalDate.of(2026, 10, 2), "a", "b", 100, true));
		empresa.agregarEnvio(new EnvioInterurbano(LocalDate.of(2026, 10, 3), "a", "b", 10, 300));
		empresa.agregarEnvio(new EnvioInternacional(LocalDate.of(2026, 10, 4), "a", "b", 1000, false));
		assertEquals(1500 + 250 + 15000, empresa.calcularMontoAPagar(INICIO, FIN), DELTA);
	}

	@Test
	void descuentoSeAplicaSobreElTotal() {
		persona.agregarEnvio(new EnvioLocal(LocalDate.of(2026, 10, 2), "a", "b", 100, true));
		persona.agregarEnvio(new EnvioInternacional(LocalDate.of(2026, 10, 4), "a", "b", 1000, false));
		assertEquals((1500 + 15000) * 0.9, persona.calcularMontoAPagar(INICIO, FIN), DELTA);
	}

	@Test
	void borde_envioEnElDiaDeInicioSeIncluye() {
		empresa.agregarEnvio(localEn(INICIO));
		assertEquals(1000, empresa.calcularMontoAPagar(INICIO, FIN), DELTA);
	}

	@Test
	void borde_envioEnElDiaDeFinSeIncluye() {
		empresa.agregarEnvio(localEn(FIN));
		assertEquals(1000, empresa.calcularMontoAPagar(INICIO, FIN), DELTA);
	}

	@Test
	void borde_envioUnDiaAntesDelInicioNoSeIncluye() {
		empresa.agregarEnvio(localEn(INICIO.minusDays(1)));
		assertEquals(0, empresa.calcularMontoAPagar(INICIO, FIN), DELTA);
	}

	@Test
	void borde_envioUnDiaDespuesDelFinNoSeIncluye() {
		empresa.agregarEnvio(localEn(FIN.plusDays(1)));
		assertEquals(0, empresa.calcularMontoAPagar(INICIO, FIN), DELTA);
	}

	@Test
	void periodoDeUnSoloDia() {
		empresa.agregarEnvio(localEn(INICIO));
		empresa.agregarEnvio(localEn(INICIO.plusDays(1)));
		assertEquals(1000, empresa.calcularMontoAPagar(INICIO, INICIO), DELTA);
	}

	@Test
	void soloSumaLosEnviosDentroDelPeriodo() {
		empresa.agregarEnvio(localEn(INICIO.minusDays(1)));
		empresa.agregarEnvio(localEn(INICIO));
		empresa.agregarEnvio(localEn(FIN));
		empresa.agregarEnvio(localEn(FIN.plusDays(1)));
		assertEquals(2000, empresa.calcularMontoAPagar(INICIO, FIN), DELTA);
	}

	@Test
	void cadaClienteSoloPagaSusEnvios() {
		persona.agregarEnvio(localEn(INICIO));
		assertEquals(0, empresa.calcularMontoAPagar(INICIO, FIN), DELTA);
	}
}