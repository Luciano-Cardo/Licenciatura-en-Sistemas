package ar.edu.unlp.info.oo1.ejercicio12;

public class CajaDeAhorro extends Cuenta{

	private double porcentaje() {
		return 0.02;
	}
	
	public CajaDeAhorro() {
		super();
	}
	
	@Override
	public void depositar(double monto){ 
		super.depositar(monto - (monto * this.porcentaje()));
	}
	
	@Override
	protected boolean puedeExtraer(double monto) {
		return this.getSaldo() >= monto + (monto * this.porcentaje());
	}
	
	@Override 
	protected void extraerSinControlar(double monto){
		super.extraerSinControlar(monto + (monto * this.porcentaje()));
	}
	
}
