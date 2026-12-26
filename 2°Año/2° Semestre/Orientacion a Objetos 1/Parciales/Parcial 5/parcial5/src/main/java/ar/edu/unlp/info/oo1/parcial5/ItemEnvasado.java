package ar.edu.unlp.info.oo1.parcial5;

public class ItemEnvasado implements Item{

	private int cantidadUnidades;
	private double precioUnitario;
	
	public ItemEnvasado(int cantidadUnidades, double precioUnitario) {
		this.cantidadUnidades = cantidadUnidades;
		this.precioUnitario = precioUnitario;
	}
	
	@Override
	public double costo() {
		return this.cantidadUnidades * this.precioUnitario;
	}
	
}
