package ar.edu.unlp.info.oo1.ejercicio17;

import java.util.ArrayList;
import java.util.List;

public class Carpeta {

	private String nombre;
	private List<Email> emails;
	
	public Carpeta(String nombre) {
		this.nombre = nombre;
		this.emails = new ArrayList<Email>();
	}
	
	public List<Email> getEmails() {
		return this.emails;
	}

	public String getNombre() {
		return this.nombre;
	}
	
	public void agregarEmail(Email email) { 
		this.emails.add(email); 
	}
	
	public void eliminarEmail(Email email) { 
		this.emails.remove(email); 
	}
	
	public void mover (Email email, Carpeta destino) {
		this.eliminarEmail(email);
		destino.agregarEmail(email);
	}
	
	public int tamaño() {
		int tamaño = this.emails.stream().mapToInt(email -> email.tamaño()).sum();
		return tamaño;
	}
	
	public Email buscar(String texto) {
		Email encontrado = this.emails.stream().filter(email -> email.contiene(texto)).findFirst().orElse(null);
		return encontrado;
	}
	
}
