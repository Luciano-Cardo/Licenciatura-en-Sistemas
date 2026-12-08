package ar.edu.unlp.info.oo1.ejercicio12;

public abstract class Cuenta {
	
	private double saldo;
	
	public Cuenta(){ 
		this.saldo = 0; 
	}
	
	public double getSaldo(){ 
		return this.saldo; 
	}
	
	public void depositar(double monto){ 
		this.saldo += monto; 
	}
	
	protected void extraerSinControlar(double monto){ 
		this.saldo -= monto; 
	}
	
	public boolean extraer(double monto){ 
		boolean sePudo = false; 
		if (this.puedeExtraer(monto)){ 
			this.extraerSinControlar(monto); 
			sePudo = true; 
		} 
		return sePudo; 
	}
	
	public boolean transferirACuenta(double monto, Cuenta cuentaDestino){ 
		boolean sePudo = false; 
		if (this.puedeExtraer(monto)){ 
			this.extraerSinControlar(monto); 
			cuentaDestino.depositar(monto); 
			sePudo = true; 
		} 
		return sePudo; 
	}
	
	protected abstract boolean puedeExtraer(double monto);
	
}
