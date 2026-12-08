package ar.edu.unlp.objetos.uno.ejercicio28;

import java.time.LocalDate;

public class RevistaDigital extends MaterialDigital{

	private int numero;
	
	public RevistaDigital(String titulo, LocalDate fechaIncorporacion, String nombreArchivo, double pesoArchivoMB, int numero) {
		super(titulo,fechaIncorporacion,nombreArchivo,pesoArchivoMB);
		this.numero = numero;
	}
	
	public int getNumero() {
		return this.numero;
	}
	
	@Override
	protected String getCarpeta() {
		return "revista";
	}
	
}
