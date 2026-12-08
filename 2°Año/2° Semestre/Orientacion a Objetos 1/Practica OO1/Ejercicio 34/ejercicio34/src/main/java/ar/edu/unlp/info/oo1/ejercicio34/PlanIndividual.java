package ar.edu.unlp.info.oo1.ejercicio34;

public class PlanIndividual extends Plan {
	
	private int minutosContratados;

	public PlanIndividual(int minutosContratados) {
		super(1);
		this.minutosContratados = minutosContratados;
	}

	public int getMinutosContratados() {
		return this.minutosContratados;
	}

	@Override
	public double calcularPrecioBase() {
		return 20 * this.minutosContratados;
	}

	@Override
	public double calcularPenalizacion(int ips, int años) {
		return this.cantidadDeIPsAdicionales(ips) * 300;
	}
}