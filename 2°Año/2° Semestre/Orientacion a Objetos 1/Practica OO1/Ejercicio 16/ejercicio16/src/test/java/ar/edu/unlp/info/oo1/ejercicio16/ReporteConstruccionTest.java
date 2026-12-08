package ar.edu.unlp.info.oo1.ejercicio16;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class ReporteConstruccionTest {
	
	private ReporteDeConstruccion r1;
	private Pieza p1;
	private Pieza p2;
	
	@BeforeEach
	void setUp() {
		r1 = new ReporteDeConstruccion();
		p1 = new Cilindro("Hierro","Rojo",7,7);
		p2 = new Esfera("Oro","Amarillo",912);
	}
	
	@Test
	void testVolumenDeMaterial() {
		r1.agregarPieza(p1);
		r1.agregarPieza(p2);
		assertEquals(r1.getPiezas().size(),2);
		assertEquals(r1.volumenDeMaterial("Hierro"),p1.calcularVolumen());
	}
	
	@Test
	void testSuperficieDeColor() {
		r1.agregarPieza(p1);
		r1.agregarPieza(p2);
		assertEquals(r1.getPiezas().size(),2);
		assertEquals(r1.superficieDeColor("Amarillo"),p2.calcularSuperficie());
	}
	
}
