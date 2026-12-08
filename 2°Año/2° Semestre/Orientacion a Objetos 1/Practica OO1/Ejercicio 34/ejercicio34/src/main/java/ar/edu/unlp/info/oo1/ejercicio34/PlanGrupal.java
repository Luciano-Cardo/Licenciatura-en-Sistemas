package ar.edu.unlp.info.oo1.ejercicio34;

public class PlanGrupal extends Plan {

	public PlanGrupal(int limiteDeIPs) {
		super(limiteDeIPs);
	}

	@Override
	public double calcularPrecioBase() {
		return 800 * this.getLimiteDeIPs();
	}

	@Override
	public double calcularPenalizacion(int ips, int años) {
		if (años > 10) {
			return 0;
		}
		return this.cantidadDeIPsAdicionales(ips) * 500;
	}
}
