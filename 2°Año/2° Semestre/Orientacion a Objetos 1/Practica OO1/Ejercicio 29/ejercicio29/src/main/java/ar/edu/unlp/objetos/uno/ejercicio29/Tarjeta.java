package ar.edu.unlp.objetos.uno.ejercicio29;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Tarjeta implements MedioDePago{
	
	private String numero;
	private String titular;
	private LocalDate vencimiento;
	private List<Compra> compras;
	
	public Tarjeta(String numero, String titular, LocalDate vencimiento) {
		this.numero = numero;
		this.titular = titular;
		this.vencimiento = vencimiento;
		this.compras = new ArrayList<>();
	}
	
	public String getNumero() {
		return this.numero;
	}
	
	public String getTitular() {
		return this.titular;
	}
	
	public LocalDate getVencimientro() {
		return this.vencimiento;
	}
	
	public List<Compra> getCompras(){
		return this.compras;
	}
	
	@Override
	public boolean autorizarPago(double monto) {
		return !LocalDate.now().isAfter(this.vencimiento);
	}
	
	@Override
	public void pagar(double monto) {
		this.compras.add(new Compra(LocalDate.now(),monto));
	}
	
}
