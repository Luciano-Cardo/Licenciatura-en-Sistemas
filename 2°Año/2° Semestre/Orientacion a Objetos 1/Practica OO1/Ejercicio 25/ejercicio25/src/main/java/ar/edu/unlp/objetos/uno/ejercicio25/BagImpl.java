package ar.edu.unlp.objetos.uno.ejercicio25;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

public class BagImpl<T> extends AbstractCollection<T> implements Bag<T> {

	private Map<T, Integer> cardinalidades;

	public BagImpl() {
		this.cardinalidades = new HashMap<T, Integer>();
	}

	@Override
	public boolean add(T element) {
		this.cardinalidades.merge(element, 1, Integer::sum);
		return true;
	}

	@Override
	public int occurrencesOf(T element) {
		return this.cardinalidades.getOrDefault(element, 0);
	}

	@Override
	public void removeOccurrence(T element) {
		int cardinalidad = this.occurrencesOf(element);
		if (cardinalidad > 1) {
			this.cardinalidades.put(element, cardinalidad - 1);
		} else if (cardinalidad == 1) {
			this.cardinalidades.remove(element);
		}
	}

	@Override
	public void removeAll(T element) {
		this.cardinalidades.remove(element);
	}

	@Override
	public int size() {
		return this.cardinalidades.values().stream().mapToInt(Integer::intValue).sum();
	}

	@Override
	public boolean contains(Object o) {
		return this.cardinalidades.containsKey(o);
	}

	@Override
	@SuppressWarnings("unchecked")
	public boolean remove(Object o) {
		boolean estaba = this.contains(o);
		this.removeOccurrence((T) o);
		return estaba;
	}

	@Override
	public void clear() {
		this.cardinalidades.clear();
	}

	@Override
	public Iterator<T> iterator() {
		List<T> elementos = new ArrayList<T>();
		this.cardinalidades.forEach((elemento, cardinalidad) -> {
			for (int i = 0; i < cardinalidad; i++) {
				elementos.add(elemento);
			}
		});
		Iterator<T> recorrido = elementos.iterator();
		return new Iterator<T>() {
			
			private T ultimo;
			private boolean puedeQuitar = false;

			public boolean hasNext() {
				return recorrido.hasNext();
			}

			public T next() {
				if (!recorrido.hasNext()) {
					throw new NoSuchElementException();
				}
				this.ultimo = recorrido.next();
				this.puedeQuitar = true;
				return this.ultimo;
			}

			public void remove() {
				if (!this.puedeQuitar) {
					throw new IllegalStateException();
				}
				removeOccurrence(this.ultimo);
				this.puedeQuitar = false;
			}
		};
	}
}