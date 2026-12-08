package ar.edu.unlp.objetos.uno.ejercicio29;

public interface MedioDePago {
	
	boolean autorizarPago(double monto);
	void pagar(double monto);
	
}
