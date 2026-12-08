package ar.edu.unlp.info.oo1.ejercicio21;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

abstract class EvenNumberSetTestBase {

	protected Set<Integer> numbers;

	protected abstract Set<Integer> crearSet();

	@BeforeEach
	void setUp() {
		numbers = crearSet();
	}

	@Test
	void inicialmenteEstaVacio() {
		assertTrue(numbers.isEmpty());
	}

	@Test
	void agregaUnParYRetornaTrue() {
		assertTrue(numbers.add(2));
		assertEquals(Set.of(2), numbers);
	}

	@Test
	void noAgregaUnImparYRetornaFalse() {
		assertFalse(numbers.add(1));
		assertTrue(numbers.isEmpty());
	}

	@Test
	void ceroEsParYSeAgrega() {
		assertTrue(numbers.add(0));
		assertTrue(numbers.contains(0));
	}

	@Test
	void parNegativoSeAgrega() {
		assertTrue(numbers.add(-4));
		assertTrue(numbers.contains(-4));
	}

	@Test
	void imparNegativoNoSeAgrega() {
		assertFalse(numbers.add(-3));
		assertTrue(numbers.isEmpty());
	}

	@Test
	void parRepetidoNoSeDuplica() {
		numbers.add(2);
		numbers.add(4);
		assertFalse(numbers.add(2));
		assertEquals(2, numbers.size());
	}

	@Test
	void nullNoSeAgrega() {
		assertFalse(numbers.add(null));
		assertTrue(numbers.isEmpty());
	}

	@Test
	void ejemploDelEnunciado() {
		numbers.add(1);
		numbers.add(2);
		numbers.add(4);
		numbers.add(2);
		assertEquals(Set.of(2, 4), numbers);
	}

	@Test
	void addAllSoloAgregaLosPares() {
		assertTrue(numbers.addAll(Arrays.asList(1, 2, 3, 4, 5, 6)));
		assertEquals(Set.of(2, 4, 6), numbers);
	}

	@Test
	void addAllSoloConImparesNoModifica() {
		assertFalse(numbers.addAll(Arrays.asList(1, 3, 5)));
		assertTrue(numbers.isEmpty());
	}

	@Test
	void containsRespondeSoloPorLosAgregados() {
		numbers.add(2);
		assertTrue(numbers.contains(2));
		assertFalse(numbers.contains(4));
		assertFalse(numbers.contains(1));
	}

	@Test
	void removeQuitaUnElemento() {
		numbers.add(2);
		numbers.add(4);
		assertTrue(numbers.remove(2));
		assertEquals(Set.of(4), numbers);
	}

	@Test
	void removeDeAusenteRetornaFalse() {
		numbers.add(2);
		assertFalse(numbers.remove(8));
		assertEquals(1, numbers.size());
	}

	@Test
	void clearVaciaElSet() {
		numbers.add(2);
		numbers.add(4);
		numbers.clear();
		assertTrue(numbers.isEmpty());
	}

	@Test
	void esIgualACualquierSetConLosMismosElementos() {
		numbers.add(2);
		numbers.add(4);
		assertEquals(new HashSet<Integer>(Arrays.asList(2, 4)), numbers);
	}

	@Test
	void iterarRecorreSoloLosPares() {
		numbers.addAll(Arrays.asList(1, 2, 3, 4));
		for (Integer n : numbers) {
			assertEquals(0, n % 2);
		}
	}
}
