package ar.edu.unlp.info.oo1.ejercicio16;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CilindroTest {
	
	private Cilindro c;
	
	@BeforeEach
	void setUp() {
		c = new Cilindro("Oro","Azul",9,12);
	}
	
	@Test
	void testCalcularVolumen() {
		assertEquals(c.calcularVolumen(),Math.PI * Math.pow(9, 2) * 12);
	}
	
	@Test
	void testCalcularSuperficie(){
		assertEquals(c.calcularSuperficie(),(2 * Math.PI * 9 * 12) + (2 * Math.PI * Math.pow(9,2)));
	}
}
