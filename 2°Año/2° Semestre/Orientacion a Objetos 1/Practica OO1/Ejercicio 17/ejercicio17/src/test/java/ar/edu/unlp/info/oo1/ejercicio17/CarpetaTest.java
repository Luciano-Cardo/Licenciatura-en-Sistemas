package ar.edu.unlp.info.oo1.ejercicio17;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CarpetaTest {
	private Carpeta origen;
	private Carpeta destino;
	private Email e1;
	private Email e2;

	@BeforeEach
	void setUp() {
		origen = new Carpeta("origen");
		destino = new Carpeta("destino");
		e1 = new Email("Hola", "Buen dia");
		e2 = new Email("Factura", "Adjunto la factura");
	}

	@Test
	void carpetaVaciaTieneTamañoCero() {
		assertEquals(0, origen.tamaño());
	}

	@Test
	void tamañoEsLaSumaDeSusEmails() {
		origen.agregarEmail(e1);
		origen.agregarEmail(e2);
		assertEquals(e1.tamaño() + e2.tamaño(), origen.tamaño());
	}

	@Test
	void buscarEnCarpetaVaciaRetornaNull() {
		assertNull(origen.buscar("Hola"));
	}

	@Test
	void buscarEncuentraEmailPorTitulo() {
		origen.agregarEmail(e1);
		origen.agregarEmail(e2);
		assertSame(e2, origen.buscar("Factura"));
	}

	@Test
	void buscarEncuentraEmailPorCuerpo() {
		origen.agregarEmail(e1);
		origen.agregarEmail(e2);
		assertSame(e1, origen.buscar("Buen"));
	}

	@Test
	void buscarSinCoincidenciaRetornaNull() {
		origen.agregarEmail(e1);
		assertNull(origen.buscar("xyz"));
	}

	@Test
	void buscarRetornaElPrimeroSiHayVarios() {
		origen.agregarEmail(e1);
		origen.agregarEmail(new Email("Hola de nuevo", "otro"));
		assertSame(e1, origen.buscar("Hola"));
	}

	@Test
	void moverQuitaDelOrigenYAgregaAlDestino() {
		origen.agregarEmail(e1);
		origen.mover(e1, destino);
		assertFalse(origen.getEmails().contains(e1));
		assertTrue(destino.getEmails().contains(e1));
	}

	@Test
	void moverNoAfectaAOtrosEmails() {
		origen.agregarEmail(e1);
		origen.agregarEmail(e2);
		origen.mover(e1, destino);
		assertEquals(1, origen.getEmails().size());
		assertTrue(origen.getEmails().contains(e2));
	}
}