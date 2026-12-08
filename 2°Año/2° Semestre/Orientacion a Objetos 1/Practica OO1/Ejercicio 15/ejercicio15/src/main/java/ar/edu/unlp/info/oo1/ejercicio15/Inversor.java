package ar.edu.unlp.info.oo1.ejercicio15;

import java.util.ArrayList;
import java.util.List;

public class Inversor {
	
    private List<Inversion> inversiones;

    public Inversor() {
        this.inversiones = new ArrayList<>();
    }

    public void agregarInversion(Inversion inversion) {
        this.inversiones.add(inversion);
    }

    public void sacarInversion(Inversion inversion) {
        this.inversiones.remove(inversion);
    }

    public double valorActual() {
        return this.inversiones.stream().mapToDouble(inversion -> inversion.valorActual()).sum();
    }
}
