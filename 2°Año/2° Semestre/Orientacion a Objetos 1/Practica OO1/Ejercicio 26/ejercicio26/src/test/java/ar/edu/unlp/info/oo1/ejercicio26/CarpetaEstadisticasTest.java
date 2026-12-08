package ar.edu.unlp.info.oo1.ejercicio26;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CarpetaEstadisticasTest {

	private static final LocalDate DIA = LocalDate.of(2026, 10, 11);

	private Carpeta carpeta;

	@BeforeEach
	void setUp() {
		carpeta = new Carpeta("inbox");
	}

	private Email emailDeTamaño(int tamaño, LocalDate fecha) {
		return new Email("", "x".repeat(tamaño), fecha);
	}

	@Test
	void carpetaVaciaTieneCeroEmails() {
		assertEquals(0, carpeta.cantidadDeEmails());
	}

	@Test
	void carpetaConUnEmail() {
		carpeta.agregarEmail(emailDeTamaño(10, DIA));
		assertEquals(1, carpeta.cantidadDeEmails());
	}

	@Test
	void carpetaConVariosEmails() {
		carpeta.agregarEmail(emailDeTamaño(10, DIA));
		carpeta.agregarEmail(emailDeTamaño(20, DIA));
		carpeta.agregarEmail(emailDeTamaño(30, DIA));
		assertEquals(3, carpeta.cantidadDeEmails());
	}

	@Test
	void quitarUnEmailLoDescuenta() {
		Email email = emailDeTamaño(10, DIA);
		carpeta.agregarEmail(email);
		carpeta.eliminarEmail(email);
		assertEquals(0, carpeta.cantidadDeEmails());
	}

	private void verificar(int pequeños, int medianos, int grandes) {
		EmailsPorCategoria categorias = carpeta.cantidadDeEmailsPorCategoria();
		assertEquals(pequeños, categorias.getPequeños());
		assertEquals(medianos, categorias.getMedianos());
		assertEquals(grandes, categorias.getGrandes());
	}

	@Test
	void carpetaVaciaTieneTodasLasCategoriasEnCero() {
		verificar(0, 0, 0);
	}

	@Test
	void borde_tamañoCeroEsPequeño() {
		carpeta.agregarEmail(emailDeTamaño(0, DIA));
		verificar(1, 0, 0);
	}

	@Test
	void tamañoIntermedioDePequeñoEsPequeño() {
		carpeta.agregarEmail(emailDeTamaño(150, DIA));
		verificar(1, 0, 0);
	}

	@Test
	void borde_tamaño300EsPequeño() {
		carpeta.agregarEmail(emailDeTamaño(300, DIA));
		verificar(1, 0, 0);
	}

	@Test
	void borde_tamaño301EsMediano() {
		carpeta.agregarEmail(emailDeTamaño(301, DIA));
		verificar(0, 1, 0);
	}

	@Test
	void tamañoIntermedioDeMedianoEsMediano() {
		carpeta.agregarEmail(emailDeTamaño(400, DIA));
		verificar(0, 1, 0);
	}

	@Test
	void borde_tamaño500EsMediano() {
		carpeta.agregarEmail(emailDeTamaño(500, DIA));
		verificar(0, 1, 0);
	}

	@Test
	void borde_tamaño501EsGrande() {
		carpeta.agregarEmail(emailDeTamaño(501, DIA));
		verificar(0, 0, 1);
	}

	@Test
	void tamañoMuyGrandeEsGrande() {
		carpeta.agregarEmail(emailDeTamaño(5000, DIA));
		verificar(0, 0, 1);
	}

	@Test
	void elTamañoIncluyeTituloYAdjuntos() {
		Email email = new Email("12345", "x".repeat(250), DIA); 
		email.agregarAdjunto(new Archivo("a".repeat(46)));
		carpeta.agregarEmail(email);
		verificar(0, 1, 0);
	}

	@Test
	void cuentaCadaCategoriaPorSeparado() {
		carpeta.agregarEmail(emailDeTamaño(10, DIA));
		carpeta.agregarEmail(emailDeTamaño(300, DIA));
		carpeta.agregarEmail(emailDeTamaño(301, DIA));
		carpeta.agregarEmail(emailDeTamaño(500, DIA));
		carpeta.agregarEmail(emailDeTamaño(501, DIA));
		carpeta.agregarEmail(emailDeTamaño(900, DIA));
		verificar(2, 2, 2);
	}

	@Test
	void carpetaVaciaTieneReporteVacio() {
		assertEquals("", carpeta.reportePorDia());
	}

	@Test
	void unEmailGeneraUnaLinea() {
		carpeta.agregarEmail(emailDeTamaño(10, DIA));
		assertEquals("11/10/2026 - 1 emails", carpeta.reportePorDia());
	}

	@Test
	void emailsDelMismoDiaSeAgrupan() {
		carpeta.agregarEmail(emailDeTamaño(10, DIA));
		carpeta.agregarEmail(emailDeTamaño(20, DIA));
		assertEquals("11/10/2026 - 2 emails", carpeta.reportePorDia());
	}

	@Test
	void ejemploDelEnunciadoSinLosDiasVacios() {
		carpeta.agregarEmail(emailDeTamaño(10, LocalDate.of(2026, 10, 11)));
		carpeta.agregarEmail(emailDeTamaño(10, LocalDate.of(2026, 10, 11)));
		carpeta.agregarEmail(emailDeTamaño(10, LocalDate.of(2026, 10, 13)));
		carpeta.agregarEmail(emailDeTamaño(10, LocalDate.of(2026, 10, 13)));
		carpeta.agregarEmail(emailDeTamaño(10, LocalDate.of(2026, 10, 13)));
		assertEquals("11/10/2026 - 2 emails\n13/10/2026 - 3 emails", carpeta.reportePorDia());
	}

	@Test
	void elReporteVaEnOrdenCronologicoAunqueSeanEmailsDesordenados() {
		carpeta.agregarEmail(emailDeTamaño(10, LocalDate.of(2026, 10, 13)));
		carpeta.agregarEmail(emailDeTamaño(10, LocalDate.of(2026, 10, 9)));
		carpeta.agregarEmail(emailDeTamaño(10, LocalDate.of(2026, 10, 11)));
		assertEquals("09/10/2026 - 1 emails\n11/10/2026 - 1 emails\n13/10/2026 - 1 emails",carpeta.reportePorDia());
	}

	@Test
	void diasEnMesesYAñosDistintosSeOrdenanPorFecha() {
		carpeta.agregarEmail(emailDeTamaño(10, LocalDate.of(2027, 1, 2)));
		carpeta.agregarEmail(emailDeTamaño(10, LocalDate.of(2026, 12, 30)));
		assertEquals("30/12/2026 - 1 emails\n02/01/2027 - 1 emails", carpeta.reportePorDia());
	}
}