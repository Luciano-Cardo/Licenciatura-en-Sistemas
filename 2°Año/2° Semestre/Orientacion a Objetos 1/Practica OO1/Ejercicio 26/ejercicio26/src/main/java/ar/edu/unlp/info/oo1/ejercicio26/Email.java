package ar.edu.unlp.info.oo1.ejercicio26;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Email {

	private String titulo;
	private String cuerpo;
	private LocalDate fechaDeRecepcion;
	private List<Archivo> adjuntos;

	public Email(String titulo, String cuerpo) {
		this(titulo, cuerpo, LocalDate.now());
	}

	public Email(String titulo, String cuerpo, LocalDate fechaDeRecepcion) {
		this.adjuntos = new ArrayList<Archivo>();
		this.titulo = titulo;
		this.cuerpo = cuerpo;
		this.fechaDeRecepcion = fechaDeRecepcion;
	}

	public String getTitulo() {
		return this.titulo;
	}

	public String getCuerpo() {
		return this.cuerpo;
	}

	public LocalDate getFechaDeRecepcion() {
		return this.fechaDeRecepcion;
	}

	public List<Archivo> getArchivos() {
		return this.adjuntos;
	}

	public void agregarAdjunto(Archivo adjunto) {
		this.adjuntos.add(adjunto);
	}

	public int tamaño() {
		int tamaño = this.getCuerpo().length() + this.getTitulo().length();
		tamaño += this.adjuntos.stream().mapToInt(archivo -> archivo.tamaño()).sum();
		return tamaño;
	}

	public boolean contiene(String texto) {
		return this.titulo.contains(texto) || this.cuerpo.contains(texto);
	}
}