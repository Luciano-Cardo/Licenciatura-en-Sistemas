package ar.edu.unlp.info.oo1.ejercicio12;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach; 
import org.junit.jupiter.api.Test;

class CuentaCorrienteTest {

	private CuentaCorriente cuentaCorriente;
	
	@BeforeEach 
	public void setUp(){ 
		this.cuentaCorriente = new CuentaCorriente(); 
	}
	
	@Test 
	public void testDepositar(){ 
		this.cuentaCorriente.depositar(100); 
		assertEquals(100.0, this.cuentaCorriente.getSaldo()); 
	}
	
	@Test
	public void testExtraerExitosoConDescubierto() {
		this.cuentaCorriente.setDescubierto(500);
		boolean resultado = this.cuentaCorriente.extraer(300);
		assertTrue(resultado);
        assertEquals(-300.0, this.cuentaCorriente.getSaldo());
	}
	
	@Test
	public void testExtraerSuperaDescubierto() {
		this.cuentaCorriente.setDescubierto(500);
		boolean resultado = this.cuentaCorriente.extraer(600);
		assertFalse(resultado);
        assertEquals(0.0, this.cuentaCorriente.getSaldo());
	}
	
	@Test
    public void testTransferirACuenta() {
        CuentaCorriente origen = new CuentaCorriente();
        CuentaCorriente destino = new CuentaCorriente();
        origen.setDescubierto(200);
        boolean sePudoTransferir300 = origen.transferirACuenta(300, destino);
        assertFalse(sePudoTransferir300);
        assertEquals(0.0, origen.getSaldo());
        assertEquals(0.0, destino.getSaldo());
        boolean sePudoTransferir100 = origen.transferirACuenta(100, destino);
        assertTrue(sePudoTransferir100);
        assertEquals(-100.0, origen.getSaldo());
        assertEquals(100.0, destino.getSaldo());
    }
	
	@Test
    public void testTransferirDesdeCuentaCorrienteACajaDeAhorro() {
        CuentaCorriente origenCC = new CuentaCorriente();
        CajaDeAhorro destinoCA = new CajaDeAhorro();
        origenCC.setDescubierto(200);
        boolean resultado = origenCC.transferirACuenta(100, destinoCA);
        assertTrue(resultado);
        assertEquals(-100.0, origenCC.getSaldo());
        assertEquals(98.0, destinoCA.getSaldo());
    }

    @Test
    public void testTransferirDesdeCajaDeAhorroACuentaCorriente() {
        CajaDeAhorro origenCA = new CajaDeAhorro();
        CuentaCorriente destinoCC = new CuentaCorriente();
        origenCA.depositar(100);
        assertEquals(98.0, origenCA.getSaldo());
        boolean resultado = origenCA.transferirACuenta(50, destinoCC);
        assertTrue(resultado);
        assertEquals(47.0, origenCA.getSaldo());
        assertEquals(50.0, destinoCC.getSaldo());
    }
	
}
