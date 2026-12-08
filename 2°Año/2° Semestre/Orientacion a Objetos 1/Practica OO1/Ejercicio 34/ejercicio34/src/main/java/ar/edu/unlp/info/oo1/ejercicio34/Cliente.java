package ar.edu.unlp.info.oo1.ejercicio34;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Cliente {

	private String nombre;
	private LocalDate fechaDeAlta;
	private Plan plan;
	private List<Actividad> actividades;

	public Cliente(String nombre, LocalDate fechaDeAlta, Plan plan) {
		this.nombre = nombre;
		this.fechaDeAlta = fechaDeAlta;
		this.plan = plan;
		this.actividades = new ArrayList<Actividad>();
	}

	public String getNombre() {
		return this.nombre;
	}

	public LocalDate getFechaDeAlta() {
		return this.fechaDeAlta;
	}

	public Plan getPlan() {
		return this.plan;
	}

	public List<Actividad> getActividades() {
		return new ArrayList<Actividad>(this.actividades);
	}

	public void cambiarPlan(Plan plan) {
		this.plan = plan;
	}

	public void registrarActividad(Actividad actividad) {
		this.actividades.add(actividad);
	}

	public double calcularMontoTotal(LocalDate inicio, LocalDate fin) {
		return this.plan.calcularPrecioBase()+ this.calcularMontoPorActividades(inicio, fin)+ this.calcularMontoPorPenalizacion(inicio, fin);
	}

	public double calcularMontoPorActividades(LocalDate inicio, LocalDate fin) {
		return this.actividades.stream().filter(actividad -> actividad.fueRealizadaEntre(inicio, fin)).mapToDouble(actividad -> actividad.calcularMonto()).sum();
	}

	public double calcularMontoPorPenalizacion(LocalDate inicio, LocalDate fin) {
		int cantidadDeIPs = this.cantidadDeIPsUtilizadasEntre(inicio, fin);
		return this.plan.calcularPenalizacion(cantidadDeIPs, this.antiguedadEnAños(fin));
	}

	public int antiguedadEnAños(LocalDate fecha) {
		return Period.between(this.fechaDeAlta, fecha).getYears();
	}

	private int cantidadDeIPsUtilizadasEntre(LocalDate inicio, LocalDate fin) {
		return (int) this.actividades.stream().filter(actividad -> actividad.fueRealizadaEntre(inicio, fin)).map(actividad -> actividad.getDireccionIP()).distinct().count();
	}
}