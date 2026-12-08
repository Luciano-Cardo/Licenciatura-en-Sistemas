package ar.edu.unlp.info.oo1.ejercicio24;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdenServicio extends Orden {

	private String descripcion;
	private int horas;
	private List<Tecnico> tecnicos;

	public OrdenServicio(LocalDate fecha, String domicilio, String descripcion, int horas) {
		super(fecha, domicilio);
		this.descripcion = descripcion;
		this.horas = horas;
		this.tecnicos = new ArrayList<Tecnico>();
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public int getHoras() {
		return this.horas;
	}

	public void agregarTecnico(Tecnico tecnico) {
		this.tecnicos.add(tecnico);
	}

	public List<Tecnico> getTecnicos() {
		return new ArrayList<Tecnico>(this.tecnicos);
	}

	@Override
	protected double calcularCostoBase() {
		return this.costoDeLosProductos() + this.costoDelTrabajo();
	}

	@Override
	protected boolean correspondeDescuento() {
		return this.horas > 10;
	}

	private double costoDelTrabajo() {
		return this.tecnicos.stream().mapToDouble(tecnico -> tecnico.getValorHora() * this.horas).sum();
	}
}