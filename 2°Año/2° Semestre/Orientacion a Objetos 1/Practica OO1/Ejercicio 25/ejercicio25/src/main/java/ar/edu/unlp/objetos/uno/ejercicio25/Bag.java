package ar.edu.unlp.objetos.uno.ejercicio25;

import java.util.Collection;

public interface Bag<T> extends Collection<T> {

	@Override
	boolean add(T element);

	int occurrencesOf(T element);

	void removeOccurrence(T element);

	void removeAll(T element);

	@Override
	int size();
}
