package ar.edu.unlp.info.oo1.ejercicio31;

public class Venta {

	private double monto;
	private MedioDePago medioDePago;

	public Venta(double monto, MedioDePago medioDePago) {
		this.monto = monto;
		this.medioDePago = medioDePago;
	}

	public double getMonto() {
		return this.monto;
	}

	public MedioDePago getMedioDePago() {
		return this.medioDePago;
	}

	public double calcularComision() {
		return this.medioDePago.calcularComision(this.monto);
	}
}