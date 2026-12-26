package ar.edu.unlp.info.oo1.parcial4;

public class EnvioEstandar implements TipoEnvio{
	
	public EnvioEstandar() {
	}
	
	@Override
	public double calcularCosto(Paquete paquete) {
		return paquete.getPeso() * 150 + paquete.getVolumen() * 0.5;
	}
	
}
