package ar.edu.unlp.info.oo1.ejercicio26;

public class EmailsPorCategoria {

	private int pequeños;
	private int medianos;
	private int grandes;

	public EmailsPorCategoria(int pequeños, int medianos, int grandes) {
		this.pequeños = pequeños;
		this.medianos = medianos;
		this.grandes = grandes;
	}

	public int getPequeños() {
		return this.pequeños;
	}

	public int getMedianos() {
		return this.medianos;
	}

	public int getGrandes() {
		return this.grandes;
	}
}
