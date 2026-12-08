package ar.edu.unlp.info.oo1.ejercicio12;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach; 
import org.junit.jupiter.api.Test;

public class CajaDeAhorroTest {

    private CajaDeAhorro cajaAhorro;

    @BeforeEach
    public void setUp() {
        this.cajaAhorro = new CajaDeAhorro();
    }

    @Test
    public void testDepositar() {
        this.cajaAhorro.depositar(100);
        assertEquals(98.0, this.cajaAhorro.getSaldo());
    }

    @Test
    public void testExtraerExitoso() {
        this.cajaAhorro.depositar(100);
        boolean resultado = this.cajaAhorro.extraer(50);
        assertTrue(resultado);
        assertEquals(47.0, this.cajaAhorro.getSaldo());
    }

    @Test
    public void testExtraerInsuficiente() {
        this.cajaAhorro.depositar(102.04081632653061);
        assertEquals(100.0, this.cajaAhorro.getSaldo(), 0.01);
        boolean resultado = this.cajaAhorro.extraer(100);
        assertFalse(resultado);
        assertEquals(100.0, this.cajaAhorro.getSaldo(), 0.01);
    }

    @Test
    public void testTransferirACuenta() {
        CajaDeAhorro origen = new CajaDeAhorro();
        CajaDeAhorro destino = new CajaDeAhorro();
        origen.depositar(100);
        assertEquals(98.0, origen.getSaldo());
        boolean sePudoTransferir98 = origen.transferirACuenta(98, destino);
        assertFalse(sePudoTransferir98);
        assertEquals(98.0, origen.getSaldo());
        assertEquals(0.0, destino.getSaldo());
        boolean sePudoTransferir50 = origen.transferirACuenta(50, destino);
        assertTrue(sePudoTransferir50);
        assertEquals(47.0, origen.getSaldo());
        assertEquals(49.0, destino.getSaldo());
    }
}