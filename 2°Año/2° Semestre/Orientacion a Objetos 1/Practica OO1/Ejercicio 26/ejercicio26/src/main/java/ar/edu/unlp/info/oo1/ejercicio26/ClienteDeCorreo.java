package ar.edu.unlp.info.oo1.ejercicio26;

import java.util.ArrayList;
import java.util.List;

public class ClienteDeCorreo {
	
	private Carpeta inbox;
	private List<Carpeta> carpetas;
	
	public ClienteDeCorreo(Carpeta inbox) {
		this.carpetas = new ArrayList<Carpeta>();
		this.inbox = inbox;
		this.carpetas.add(inbox);
	}
	public Carpeta getInbox() { 
		return this.inbox; 
	}
	
	public List<Carpeta> getCarpetas() { 
		return this.carpetas; 
		}
	
	public void agregarCarpeta(Carpeta carpeta) { 
		this.carpetas.add(carpeta); 
	}
	
	public void recibir(Email email) { 
		this.inbox.agregarEmail(email); 
	}
	
	public int espacioOcupado() {
		return this.carpetas.stream().mapToInt(carpeta -> carpeta.tamaño()).sum();
	}
	
	public int cantidadTotalDeEmails() {
		return this.carpetas.stream().mapToInt(carpeta -> carpeta.cantidadDeEmails()).sum();
	}

	public void mover(Email email, Carpeta origen, Carpeta destino) { 
		origen.mover(email, destino); 
	}
	
	public Email buscar(String texto) {
		return this.carpetas.stream().map(carpeta -> carpeta.buscar(texto)).filter(email -> email != null).findFirst().orElse(null);
	}
}