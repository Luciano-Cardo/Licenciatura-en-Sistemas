package ar.edu.unlp.info.oo1.ejercicio21;

import java.util.AbstractSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/**
 * Alternativa 2: composicion y delegacion. Contiene un Set<Integer> al que le
 * delega las responsabilidades; solo filtra lo que se agrega.
 * AbstractSet implementa Set<Integer> (equals, hashCode, addAll, removeAll, etc.)
 * en terminos de iterator(), size() y add().
 */
public class EvenNumberSetDelegado extends AbstractSet<Integer> {

	private Set<Integer> numeros;

	public EvenNumberSetDelegado() {
		this.numeros = new HashSet<Integer>();
	}

	@Override
	public boolean add(Integer numero) {
		if (numero == null || numero % 2 != 0) {
			return false;
		}
		return this.numeros.add(numero);
	}

	@Override
	public Iterator<Integer> iterator() {
		return this.numeros.iterator();
	}

	@Override
	public int size() {
		return this.numeros.size();
	}

	@Override
	public boolean contains(Object o) {
		return this.numeros.contains(o);
	}

	@Override
	public boolean remove(Object o) {
		return this.numeros.remove(o);
	}

	@Override
	public void clear() {
		this.numeros.clear();
	}
}
