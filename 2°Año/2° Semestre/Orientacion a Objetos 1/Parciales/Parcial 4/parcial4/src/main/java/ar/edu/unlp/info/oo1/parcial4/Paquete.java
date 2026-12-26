package ar.edu.unlp.info.oo1.parcial4;

public class Paquete {
	
	private double peso;
	private double volumen;
	private double distancia;
	private TipoEnvio tipoEnvio;
	
	public Paquete(double peso, double volumen, double distancia, TipoEnvio tipoEnvio) {
		this.peso = peso;
		this.volumen = volumen;
		this.distancia = distancia;
		this.tipoEnvio = tipoEnvio;
	}
	
	public double getPeso() {
		return this.peso;
	}
	
	public double getVolumen() {
		return this.volumen;
	}
	
	public double getDistancia() {
		return this.distancia;
	}
	
	public double calcularCosto() {
		return tipoEnvio.calcularCosto(this);
	}
	
	public void cambiarTipoEnvio(TipoEnvio tipoEnvio) {
		this.tipoEnvio = tipoEnvio;
	}
	
}
