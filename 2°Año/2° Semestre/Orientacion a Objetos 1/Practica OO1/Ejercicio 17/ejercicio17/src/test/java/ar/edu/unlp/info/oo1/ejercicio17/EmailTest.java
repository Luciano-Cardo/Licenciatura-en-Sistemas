package ar.edu.unlp.info.oo1.ejercicio17;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EmailTest {
	private Email email;

	@BeforeEach
	void setUp() {
		email = new Email("Hola", "Buen dia");
	}

	@Test
	void tamañoSinAdjuntosEsTituloMasCuerpo() {
		assertEquals(12, email.tamaño());
	}

	@Test
	void tamañoConTituloYCuerpoVaciosEsCero() {
		assertEquals(0, new Email("", "").tamaño());
	}

	@Test
	void tamañoConUnAdjuntoLoSuma() {
		email.agregarAdjunto(new Archivo("a.txt"));
		assertEquals(17, email.tamaño());
	}

	@Test
	void tamañoConVariosAdjuntosLosSumaATodos() {
		email.agregarAdjunto(new Archivo("a.txt"));
		email.agregarAdjunto(new Archivo("foto.png"));
		assertEquals(25, email.tamaño());
	}

	@Test
	void contieneTextoEnElTitulo() {
		assertTrue(email.contiene("Hol"));
	}

	@Test
	void contieneTextoEnElCuerpo() {
		assertTrue(email.contiene("dia"));
	}

	@Test
	void noContieneTextoAusente() {
		assertFalse(email.contiene("xyz"));
	}

	@Test
	void textoVacioSiempreEstaContenido() {
		assertTrue(email.contiene(""));
	}

	@Test
	void noBuscaEnLosNombresDeAdjuntos() {
		email.agregarAdjunto(new Archivo("secreto.txt"));
		assertFalse(email.contiene("secreto"));
	}
}
