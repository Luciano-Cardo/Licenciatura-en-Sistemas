package ar.edu.unlp.info.oo1.ejercicio10;

import java.util.ArrayList;
import java.util.List;

public class Farola {
	
	private boolean encendida; 
	private List<Farola> lista;
	
	/*
	* Crear una farola. Debe inicializarla como apagada
	*/
	public Farola () {
		this.encendida = false;
		this.lista = new ArrayList<Farola>();
	}
	/*
	* Crea la relación de vecinos entre las farolas. La relación de vecinos entre las farolas es recíproca, es decir el receptor del mensaje será vecino de otraFarola, al igual que otraFarola también se convertirá en vecina del receptor del mensaje
	*/
	public void pairWithNeighbor( Farola otraFarola ) {
		if (!this.lista.contains(otraFarola)) { 
			this.lista.add(otraFarola); otraFarola.pairWithNeighbor(this); 
		}
	}

	/*
	* Retorna sus farolas vecinas
	*/
	public List<Farola> getNeighbors (){
		return this.lista;
	}


	/*
	* Si la farola no está encendida, la enciende y propaga la acción.
	*/
	public void turnOn() {
		if(this.isOff()) {
			this.encendida = true;
			for (Farola vecina : this.lista) {
				vecina.turnOn();
			}
		}
	}

	/*
	* Si la farola no está apagada, la apaga y propaga la acción.
	*/
	public void turnOff() {
		if(this.isOn()) {
			this.encendida = false;
			for (Farola vecina : this.lista) {
				vecina.turnOff();
			}
		}
	}

	/*
	* Retorna true si la farola está encendida.
	*/
	public boolean isOn() {
		if(this.encendida == true) {
			return true;
		}else {
			return false;
		}
	}

	/*
	* Retorna true si la farola está apagada.
	*/
	public boolean isOff() {
		if(this.encendida == false) {
			return true;
		}else {
			return false;
		}
	}

	
}
