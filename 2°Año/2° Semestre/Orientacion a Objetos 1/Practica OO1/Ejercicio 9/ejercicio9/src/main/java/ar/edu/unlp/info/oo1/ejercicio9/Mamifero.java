package ar.edu.unlp.info.oo1.ejercicio9;

import java.time.LocalDate;

public class Mamifero {

	private String identificador;
	private String especie;
	private LocalDate fechaNacimiento;
	private Mamifero padre;
	private Mamifero madre;
	
	public Mamifero(String identificador) {
		this.identificador = identificador;
	}
	
	public Mamifero() {
	}
	
	public String getIdentificador() {
		return identificador;
	}
	
	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}
	
	public String getEspecie() {
		return especie;
	}
	
	public void setEspecie(String especie) {
		this.especie = especie;
	}
	
	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}
	
	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	
	public Mamifero getPadre() {
		return padre;
	}
	
	public void setPadre(Mamifero padre) {
		this.padre = padre;
	}
	
	public Mamifero getMadre() {
		return madre;
	}
	
	public void setMadre(Mamifero madre) {
		this.madre = madre;
	}
	
	public Mamifero getAbueloMaterno() {
		Mamifero abuelo = null;
		if(this.madre != null) {
			abuelo = this.madre.getPadre();
		}
		return abuelo;
	}
	
	public Mamifero getAbuelaMaterna() {
		Mamifero abuela = null;
		if(this.madre != null) {
			abuela = this.madre.getMadre();
		}
		return abuela;
	}
	
	public Mamifero getAbueloPaterno() {
		Mamifero abuelo = null;
		if(this.padre != null) {
			abuelo = this.padre.getPadre();
		}
		return abuelo;
	}
	
	public Mamifero getAbuelaPaterna() {
		Mamifero abuela = null;
		if(this.padre != null) {
			abuela = this.padre.getMadre();
		}
		return abuela;
	}
	
	public Boolean tieneComoAncestroA(Mamifero unMamifero) {
		boolean esAncestro = false;
		if(unMamifero != null) {
			esAncestro = unMamifero.equals(this.padre) || unMamifero.equals(this.madre) 
					     || (this.padre != null && this.padre.tieneComoAncestroA(unMamifero))
					     || (this.madre != null && this.madre.tieneComoAncestroA(unMamifero));
		}
		return esAncestro;
	}
	
}
