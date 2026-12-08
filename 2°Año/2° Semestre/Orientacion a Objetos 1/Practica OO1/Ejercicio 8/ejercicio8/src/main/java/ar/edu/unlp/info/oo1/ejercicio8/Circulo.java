package ar.edu.unlp.info.oo1.ejercicio8;

public class Circulo implements Figura2D{
	
	private double radio; 

    public Circulo() {
    }

    public Circulo(double radio) {
        this.radio = radio;
    }

    public double getRadio() {
        return this.radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public double getDiametro() {
        return this.radio * 2;
    }

    @Override
    public double getPerimetro() {
        return Math.PI * this.getDiametro();
    }

    @Override
    public double getArea() {
        return Math.PI * (this.radio * this.radio);
    }
	
}
