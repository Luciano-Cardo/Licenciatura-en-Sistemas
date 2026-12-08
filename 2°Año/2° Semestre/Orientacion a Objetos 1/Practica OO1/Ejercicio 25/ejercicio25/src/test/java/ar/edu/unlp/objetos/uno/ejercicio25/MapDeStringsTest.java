package ar.edu.unlp.objetos.uno.ejercicio25;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MapDeStringsTest {

	private Map<String, Integer> goles;

	@BeforeEach
	void setUp() {
		goles = new HashMap<String, Integer>();
		goles.put("Lionel Messi", 111);
		goles.put("Gabriel Batistuta", 56);
		goles.put("Kun Agüero", 42);
	}

	@Test
	void practicaCompleta() {
		assertEquals(3, goles.size());
		assertEquals(111, goles.get("Lionel Messi"));
		assertEquals(42, goles.remove("Kun Agüero"));
		assertFalse(goles.containsKey("Kun Agüero"));
		assertEquals(2, goles.size());
		goles.put("Lionel Messi", 112);
		assertEquals(112, goles.get("Lionel Messi"));
		Integer anterior = goles.put("Gabriel Batistuta", 57);
		assertEquals(56, anterior);
		assertEquals(2, goles.size());
		assertEquals(1, goles.keySet().stream().filter(k -> k.equals("Gabriel Batistuta")).count());
		int total = goles.values().stream().mapToInt(Integer::intValue).sum();
		assertEquals(169, total);
	}

	@Test
	void consultarUnaClaveInexistenteRetornaNull() {
		assertNull(goles.get("Diego Maradona"));
		assertFalse(goles.containsKey("Diego Maradona"));
	}

	@Test
	void eliminarUnaClaveInexistenteNoHaceNada() {
		assertNull(goles.remove("Diego Maradona"));
		assertEquals(3, goles.size());
	}

	@Test
	void permiteValoresRepetidos() {
		goles.put("Diego Maradona", 56);
		assertEquals(4, goles.size());
	}

	@Test
	void totalDeGolesInicial() {
		assertEquals(209, goles.values().stream().mapToInt(Integer::intValue).sum());
	}
}
