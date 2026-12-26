package ar.edu.unlp.info.oo1.parcial5;

public class ItemGranel implements Item{

	private double kilos;
	private double precioPorKilo;
	private boolean importado;
	
	public ItemGranel(double kilos, double precioPorKilo, boolean importado) {
		this.kilos = kilos;
		this.precioPorKilo = precioPorKilo;
		this.importado = importado;
	}
	
	@Override
	public double costo() {
		double total= this.kilos * this.precioPorKilo; 
		return this.importado ? total * 1.25 : total;
	}
	
}
