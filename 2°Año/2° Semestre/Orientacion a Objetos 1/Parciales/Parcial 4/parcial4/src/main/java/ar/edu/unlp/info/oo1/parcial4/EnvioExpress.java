package ar.edu.unlp.info.oo1.parcial4;

public class EnvioExpress implements TipoEnvio{

	public EnvioExpress() {
	}
	
	@Override
	public double calcularCosto(Paquete paquete) {
		return paquete.getPeso() * 400 + paquete.getVolumen() * 1.2 + paquete.getDistancia() * 50;
	}
	
}
