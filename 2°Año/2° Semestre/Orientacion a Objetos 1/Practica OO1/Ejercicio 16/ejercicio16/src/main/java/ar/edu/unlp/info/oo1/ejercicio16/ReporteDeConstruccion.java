package ar.edu.unlp.info.oo1.ejercicio16;

import java.util.ArrayList;
import java.util.List;

public class ReporteDeConstruccion {
	
	private List<Pieza> piezas;
	
	public ReporteDeConstruccion() {
		this.piezas = new ArrayList<Pieza>();
	}
	
	public void agregarPieza(Pieza pieza) {
		this.piezas.add(pieza);
	}
	
	public List<Pieza> getPiezas(){
		return this.piezas;
	}
	
	public double volumenDeMaterial(String nombreDeMaterial) {
		double volumenTotal = this.piezas.stream()
								.filter(pieza -> pieza.getMaterial().equalsIgnoreCase(nombreDeMaterial))
								.mapToDouble (pieza -> pieza.calcularVolumen()).sum();
		return volumenTotal;
	}
	
	public double superficieDeColor(String color) {
		double superficieTotal = this.piezas.stream()
									.filter(pieza -> pieza.getColor().equalsIgnoreCase(color))
									.mapToDouble(pieza -> pieza.calcularSuperficie()).sum();
		return superficieTotal;
	}	
	
}
