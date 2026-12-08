package ar.edu.unlp.info.oo1.ejercicio15;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InversorTest {
    private Inversor inversor;
    private Inversion acciones;
    private Inversion plazoFijo;

    @BeforeEach
    void setUp() {
        inversor = new Inversor();
        acciones = new InversionEnAcciones("YPF", 10, 150);
        plazoFijo = new PlazoFijo(LocalDate.now().minusDays(10), 1000, 1);
    }

    @Test
    void sinInversionesValeCero() {
        assertEquals(0, inversor.valorActual(), 0.001);
    }

    @Test
    void conUnaInversionValeLoQueElla() {
        inversor.agregarInversion(acciones);
        assertEquals(1500, inversor.valorActual(), 0.001);
    }

    @Test
    void sumaInversionesDeDistintoTipo() {
        inversor.agregarInversion(acciones);
        inversor.agregarInversion(plazoFijo);
        assertEquals(2600, inversor.valorActual(), 0.001);
    }

    @Test
    void sacarUnaInversionDejaDeSumarla() {
        inversor.agregarInversion(acciones);
        inversor.agregarInversion(plazoFijo);
        inversor.sacarInversion(acciones);
        assertEquals(1100, inversor.valorActual(), 0.001);
    }

    @Test
    void sacarLaUnicaInversionDejaCero() {
        inversor.agregarInversion(acciones);
        inversor.sacarInversion(acciones);
        assertEquals(0, inversor.valorActual(), 0.001);
    }

    @Test
    void sacarUnaInversionAjenaNoModificaElValor() {
        inversor.agregarInversion(acciones);
        inversor.sacarInversion(plazoFijo);
        assertEquals(1500, inversor.valorActual(), 0.001);
    }
}