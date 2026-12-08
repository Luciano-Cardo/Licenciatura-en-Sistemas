package ar.edu.unlp.info.oo1.ejercicio30;

public class ClienteCorporativo extends Cliente {

	private String cuit;

	public ClienteCorporativo(String nombreDeLaEmpresa, String direccion, String cuit) {
		super(nombreDeLaEmpresa, direccion);
		this.cuit = cuit;
	}

	public String getCuit() {
		return this.cuit;
	}

	@Override
	protected double aplicarDescuento(double monto) {
		return monto;
	}
}