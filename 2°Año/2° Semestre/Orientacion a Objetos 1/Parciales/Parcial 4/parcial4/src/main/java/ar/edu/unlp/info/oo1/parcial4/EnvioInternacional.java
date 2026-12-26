package ar.edu.unlp.info.oo1.parcial4;

public class EnvioInternacional extends EnvioExpress{
	
	public EnvioInternacional() {
		super();
	}
	
	@Override
	public double calcularCosto(Paquete paquete) {
		return super.calcularCosto(paquete) * 1.8 + 2000;
	}
}
