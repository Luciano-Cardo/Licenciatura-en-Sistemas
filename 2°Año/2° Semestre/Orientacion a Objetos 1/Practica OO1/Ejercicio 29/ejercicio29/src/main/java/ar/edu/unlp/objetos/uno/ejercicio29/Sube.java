package ar.edu.unlp.objetos.uno.ejercicio29;

public class Sube {
	
	private double saldo;
	
	public Sube(double saldo) {
		this.saldo = saldo;
	}
	
	public double getSaldo() {
		return this.saldo;
	}
	
	public boolean autorizarPago(double monto) {
		return this.saldo >= monto;
	}
	
	public void pagar(double monto) {
		this.saldo = this.saldo - monto;
	}
	
	public boolean recargar(double monto, Tarjeta tarjeta) {
		if(tarjeta.autorizarPago(monto)) {
			saldo = saldo + monto;
			tarjeta.pagar(monto);
			return true;
		}
		return false;
	}
	
}
