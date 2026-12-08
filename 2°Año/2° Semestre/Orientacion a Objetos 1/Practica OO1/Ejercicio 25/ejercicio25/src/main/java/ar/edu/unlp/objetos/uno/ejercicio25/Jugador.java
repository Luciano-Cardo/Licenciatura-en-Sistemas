package ar.edu.unlp.objetos.uno.ejercicio25;

import java.util.Objects;

public class Jugador {

	private String apellido;
	private String nombre;

	public Jugador(String apellido, String nombre) {
		this.apellido = apellido;
		this.nombre = nombre;
	}

	public String getApellido() {
		return this.apellido;
	}

	public String getNombre() {
		return this.nombre;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Jugador)) {
			return false;
		}
		Jugador otro = (Jugador) obj;
		return Objects.equals(this.apellido, otro.apellido) && Objects.equals(this.nombre, otro.nombre);
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.apellido, this.nombre);
	}
}
