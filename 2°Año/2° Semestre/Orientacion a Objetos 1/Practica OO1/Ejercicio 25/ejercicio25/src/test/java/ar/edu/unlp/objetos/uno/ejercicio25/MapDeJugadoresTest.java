package ar.edu.unlp.objetos.uno.ejercicio25;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MapDeJugadoresTest {

	private Map<Jugador, Integer> goles;

	@BeforeEach
	void setUp() {
		goles = new HashMap<Jugador, Integer>();
		goles.put(new Jugador("Messi", "Lionel"), 111);
		goles.put(new Jugador("Batistuta", "Gabriel"), 56);
		goles.put(new Jugador("Agüero", "Kun"), 42);
	}

	@Test
	void practicaCompleta() {
		assertEquals(3, goles.size());
		assertEquals(42, goles.remove(new Jugador("Agüero", "Kun")));
		assertEquals(2, goles.size());
		goles.put(new Jugador("Messi", "Lionel"), 112);
		assertEquals(112, goles.get(new Jugador("Messi", "Lionel")));
		Integer anterior = goles.put(new Jugador("Batistuta", "Gabriel"), 57);
		assertEquals(56, anterior);
		assertEquals(2, goles.size());
		assertEquals(169, goles.values().stream().mapToInt(Integer::intValue).sum());
	}

	@Test
	void jugadoresConMismosDatosSonLaMismaClave() {
		assertTrue(goles.containsKey(new Jugador("Messi", "Lionel")));
		assertFalse(goles.containsKey(new Jugador("Messi", "Thiago")));
	}
}