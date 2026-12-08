package ar.edu.unlp.info.oo1.ejercicio16;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PrismaRectangularTest {

	private PrismaRectangular p;
	
	@BeforeEach
	void setUp() {
		p = new PrismaRectangular("Hierro","Gris",5,4,1);
	}
	
	@Test
	void testCalcularVolumen() {
		assertEquals(p.calcularVolumen(),5*4*1);
	}
	
	@Test
	void testCalcularSuperficie(){
		assertEquals(p.calcularSuperficie(),2 * (5 * 4 + 5 * 1 + 4 * 1));
	}
	
}
