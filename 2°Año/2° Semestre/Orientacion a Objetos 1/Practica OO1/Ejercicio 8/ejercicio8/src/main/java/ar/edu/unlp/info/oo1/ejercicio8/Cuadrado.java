package ar.edu.unlp.info.oo1.ejercicio8;

public class Cuadrado implements Figura2D{

	private double lado;

    public Cuadrado() {
    }

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    public double getLado() {
        return this.lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    @Override
    public double getPerimetro() {
        return this.lado * 4;
    }

    @Override
    public double getArea() {
        return this.lado * this.lado;
    }
	
}
