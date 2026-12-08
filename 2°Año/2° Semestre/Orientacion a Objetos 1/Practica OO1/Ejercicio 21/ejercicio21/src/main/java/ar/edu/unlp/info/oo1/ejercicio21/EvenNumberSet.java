package ar.edu.unlp.info.oo1.ejercicio21;

import java.util.HashSet;

/**
 * Alternativa 1: herencia. Se subclasifica HashSet<Integer> y se redefine add().
 * HashSet no redefine addAll(): hereda el de AbstractCollection, que invoca add()
 * por cada elemento, por lo que el filtro tambien alcanza a addAll().
 */
public class EvenNumberSet extends HashSet<Integer> {

	private static final long serialVersionUID = 1L;

	@Override
	public boolean add(Integer numero) {
		if (numero == null || numero % 2 != 0) {
			return false;
		}
		return super.add(numero);
	}
}