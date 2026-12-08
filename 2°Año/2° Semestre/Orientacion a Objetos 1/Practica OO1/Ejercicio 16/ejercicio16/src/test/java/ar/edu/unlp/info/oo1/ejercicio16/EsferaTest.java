package ar.edu.unlp.info.oo1.ejercicio16;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EsferaTest {
	
	private Esfera e;
	
	@BeforeEach
	void setUp() {
		e = new Esfera("Hierro","Gris",5);
	}
	
	@Test
	void testCalcularVolumen() {
		assertEquals(e.calcularVolumen(),4/3 * Math.PI * Math.pow(5, 3));
	}
	
	@Test
	void testCalcularSuperficie(){
		assertEquals(e.calcularSuperficie(),4 * Math.PI * Math.pow(5, 2));
	}
	
}
