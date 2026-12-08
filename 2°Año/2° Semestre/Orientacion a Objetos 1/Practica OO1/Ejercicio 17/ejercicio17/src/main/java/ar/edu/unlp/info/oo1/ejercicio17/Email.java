package ar.edu.unlp.info.oo1.ejercicio17;

import java.util.ArrayList;
import java.util.List;

public class Email {

	private String titulo;
	private String cuerpo;
	private List<Archivo> adjuntos;
	
	public Email(String titulo, String cuerpo) {
		this.adjuntos = new ArrayList<Archivo>();
		this.titulo = titulo;
		this.cuerpo = cuerpo;
	}
	
	public String getTitulo() {
		return this.titulo;
	}
	public String getCuerpo() {
		return this.cuerpo;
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
