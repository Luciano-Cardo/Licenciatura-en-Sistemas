package ar.edu.unlp.objetos.uno.ejercicio25;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Iterator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BagImplTest {

	private Bag<String> bag;

	@BeforeEach
	void setUp() {
		bag = new BagImpl<String>();
	}

	@Test
	void unBagNuevoEstaVacio() {
		assertTrue(bag.isEmpty());
		assertEquals(0, bag.size());
	}

	@Test
	void addRetornaTrueYAgregaElElemento() {
		assertTrue(bag.add("a"));
		assertEquals(1, bag.occurrencesOf("a"));
		assertTrue(bag.contains("a"));
	}

	@Test
	void addDeUnElementoRepetidoIncrementaLaCardinalidad() {
		bag.add("a");
		bag.add("a");
		bag.add("a");
		assertEquals(3, bag.occurrencesOf("a"));
	}

	@Test
	void occurrencesOfDeUnElementoAusenteEsCero() {
		assertEquals(0, bag.occurrencesOf("z"));
	}

	@Test
	void removeOccurrenceDecrementaEnUno() {
		bag.add("a");
		bag.add("a");
		bag.add("a");
		bag.removeOccurrence("a");
		assertEquals(2, bag.occurrencesOf("a"));
	}

	@Test
	void removeOccurrenceDeLaUltimaOcurrenciaLoQuitaDelBag() {
		bag.add("a");
		bag.removeOccurrence("a");
		assertEquals(0, bag.occurrencesOf("a"));
		assertFalse(bag.contains("a"));
		assertTrue(bag.isEmpty());
	}

	@Test
	void removeOccurrenceDeUnElementoAusenteNoHaceNada() {
		bag.add("a");
		bag.removeOccurrence("z");
		assertEquals(1, bag.size());
	}

	@Test
	void removeAllQuitaTodasLasOcurrencias() {
		bag.add("a");
		bag.add("a");
		bag.add("b");
		bag.removeAll("a");
		assertEquals(0, bag.occurrencesOf("a"));
		assertEquals(1, bag.occurrencesOf("b"));
	}

	@Test
	void removeAllDeUnElementoAusenteNoHaceNada() {
		bag.add("a");
		bag.removeAll("z");
		assertEquals(1, bag.size());
	}

	@Test
	void sizeEsLaSumaDeLasCardinalidades() {
		bag.add("a");
		bag.add("a");
		bag.add("b");
		bag.add("c");
		bag.add("c");
		bag.add("c");
		assertEquals(6, bag.size());
	}

	@Test
	void sizeSeActualizaAlQuitar() {
		bag.add("a");
		bag.add("a");
		bag.add("b");
		bag.removeOccurrence("a");
		assertEquals(2, bag.size());
		bag.removeAll("a");
		assertEquals(1, bag.size());
	}

	@Test
	void elIteradorRecorreCadaElementoTantasVecesComoSuCardinalidad() {
		bag.add("a");
		bag.add("a");
		bag.add("b");
		int a = 0;
		int b = 0;
		for (String s : bag) {
			if (s.equals("a")) {
				a++;
			} else {
				b++;
			}
		}
		assertEquals(2, a);
		assertEquals(1, b);
	}

	@Test
	void elIteradorDeUnBagVacioNoTieneElementos() {
		assertFalse(bag.iterator().hasNext());
	}

	@Test
	void removeDeCollectionQuitaUnaOcurrencia() {
		bag.add("a");
		bag.add("a");
		assertTrue(bag.remove("a"));
		assertEquals(1, bag.occurrencesOf("a"));
		assertFalse(bag.remove("z"));
	}

	@Test
	void addAllAgregaTodosLosElementos() {
		bag.addAll(Arrays.asList("a", "b", "a"));
		assertEquals(2, bag.occurrencesOf("a"));
		assertEquals(1, bag.occurrencesOf("b"));
		assertEquals(3, bag.size());
	}

	@Test
	void containsAllConsideraSoloLaPresencia() {
		bag.addAll(Arrays.asList("a", "b"));
		assertTrue(bag.containsAll(Arrays.asList("a", "b", "a")));
		assertFalse(bag.containsAll(Arrays.asList("a", "z")));
	}

	@Test
	void clearVaciaElBag() {
		bag.addAll(Arrays.asList("a", "a", "b"));
		bag.clear();
		assertTrue(bag.isEmpty());
		assertEquals(0, bag.occurrencesOf("a"));
	}

	@Test
	void removeDelIteradorQuitaUnaOcurrencia() {
		bag.addAll(Arrays.asList("a", "a", "b"));
		Iterator<String> it = bag.iterator();
		String quitado = it.next();
		it.remove();
		assertEquals(2, bag.size());
		int esperado = quitado.equals("a") ? 1 : 0;
		assertEquals(esperado, bag.occurrencesOf(quitado));
	}

	@Test
	void toArrayTieneTodasLasOcurrencias() {
		bag.addAll(Arrays.asList("a", "a", "b"));
		assertEquals(3, bag.toArray().length);
	}

	@Test
	void funcionaConCualquierTipoDeElemento() {
		Bag<Integer> numeros = new BagImpl<Integer>();
		numeros.add(1);
		numeros.add(1);
		numeros.add(2);
		assertEquals(2, numeros.occurrencesOf(1));
		assertEquals(3, numeros.size());
	}
}