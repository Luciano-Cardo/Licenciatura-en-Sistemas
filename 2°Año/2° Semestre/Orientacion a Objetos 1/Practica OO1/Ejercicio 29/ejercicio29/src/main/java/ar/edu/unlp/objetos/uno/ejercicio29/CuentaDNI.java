package ar.edu.unlp.objetos.uno.ejercicio29;

public class CuentaDNI implements MedioDePago{

	private String sucursal;
	private String numero;
	private double saldo;
	
	public CuentaDNI(String sucursal, String numero, double saldo) {
		this.sucursal = sucursal;
		this.numero = numero;
		this.saldo = saldo;
	}
	
	public String getSucursal() {
		return this.sucursal;
	}
	
	public String getNumero() {
		return this.numero;
	}
	
	public double getSaldo() {
		return this.saldo;
	}
	
	@Override
	public boolean autorizarPago(double monto) {
		return this.saldo >= monto;
	}
	
	@Override 
	public void pagar(double monto) {
		this.saldo = this.saldo - monto;
	}
	
}
