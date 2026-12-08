package ar.edu.unlp.info.oo1.ejercicio34;

public abstract class Plan {

	private int limiteDeIPs;

	public Plan(int limiteDeIPs) {
		this.limiteDeIPs = limiteDeIPs;
	}

	public int getLimiteDeIPs() {
		return this.limiteDeIPs;
	}

	public abstract double calcularPrecioBase();

	public abstract double calcularPenalizacion(int ips, int años);

	protected int cantidadDeIPsAdicionales(int ips) {
		return Math.max(0, ips - this.limiteDeIPs);
	}
}