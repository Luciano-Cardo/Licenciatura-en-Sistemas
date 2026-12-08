package ar.edu.unlp.info.oo1.ejercicio30;

public class PersonaFisica extends Cliente {
	
	private String dni;

	public PersonaFisica(String nombre, String direccion, String dni) {
		super(nombre, direccion);
		this.dni = dni;
	}

	public String getDni() {
		return this.dni;
	}

	@Override
	protected double aplicarDescuento(double monto) {
		return monto * (1 - 0.10);
	}
}