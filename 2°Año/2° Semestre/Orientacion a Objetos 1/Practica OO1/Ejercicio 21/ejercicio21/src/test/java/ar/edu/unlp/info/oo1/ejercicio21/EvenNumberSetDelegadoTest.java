package ar.edu.unlp.info.oo1.ejercicio21;

import java.util.Set;

class EvenNumberSetDelegadoTest extends EvenNumberSetTestBase {
	@Override
	protected Set<Integer> crearSet() {
		return new EvenNumberSetDelegado();
	}
}