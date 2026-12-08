package ar.edu.unlp.info.oo1.ejercicio8;

public class Figura3D {
	
	private double altura;
    private Figura2D caraBasal; 

    public Figura3D() {
    }

    public double getAltura() {
        return this.altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public Figura2D getCaraBasal() {
        return this.caraBasal;
    }

    public void setCaraBasal(Figura2D caraBasal) {
        this.caraBasal = caraBasal;
    }

    public double getSuperficieExterior() {
        return (2 * this.caraBasal.getArea()) + (this.caraBasal.getPerimetro() * this.altura);
    }

    public double getVolumen() {
        return this.caraBasal.getArea() * this.altura;
    }
	
}
