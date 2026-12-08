package ar.edu.unlp.info.oo1.ejercicio17;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ArchivoTest {

	@Test
	void nombreVacioTieneTamañoCero() {
		assertEquals(0, new Archivo("").tamaño());
	}

	@Test
	void nombreDeUnCaracterTieneTamañoUno() {
		assertEquals(1, new Archivo("a").tamaño());
	}

	@Test
	void tamañoEsElLargoDelNombre() {
		assertEquals(9, new Archivo("datos.pdf").tamaño());
	}
}
