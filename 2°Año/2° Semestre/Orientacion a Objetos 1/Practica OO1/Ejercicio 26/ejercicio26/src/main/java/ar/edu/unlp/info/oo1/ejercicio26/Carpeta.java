package ar.edu.unlp.info.oo1.ejercicio26;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;
import ar.edu.unlp.info.oo1.ejercicio25.Bag;
import ar.edu.unlp.info.oo1.ejercicio25.BagImpl;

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

	public void mover(Email email, Carpeta destino) {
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

	public int cantidadDeEmails() {
		return this.emails.size();
	}

	public EmailsPorCategoria cantidadDeEmailsPorCategoria() {
		int pequeños = (int) this.emails.stream().filter(email -> email.tamaño() <= 300).count();
		int medianos = (int) this.emails.stream().filter(email -> email.tamaño() > 300 && email.tamaño() <= 500).count();
		int grandes = (int) this.emails.stream().filter(email -> email.tamaño() > 500).count();
		return new EmailsPorCategoria(pequeños, medianos, grandes);
	}

	public String reportePorDia() {
		Bag<LocalDate> emailsPorDia = new BagImpl<LocalDate>();
		this.emails.forEach(email -> emailsPorDia.add(email.getFechaDeRecepcion()));
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		return new TreeSet<LocalDate>(emailsPorDia).stream().map(dia -> dia.format(formato) + " - " + emailsPorDia.occurrencesOf(dia) + " emails").collect(Collectors.joining("\n"));
	}
}