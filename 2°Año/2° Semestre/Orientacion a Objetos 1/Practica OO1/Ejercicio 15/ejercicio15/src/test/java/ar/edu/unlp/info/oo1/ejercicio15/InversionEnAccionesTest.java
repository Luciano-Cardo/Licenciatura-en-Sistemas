package ar.edu.unlp.info.oo1.ejercicio15;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class InversionEnAccionesTest {

    @Test
    void sinAccionesValeCero() {
        assertEquals(0, new InversionEnAcciones("YPF", 0, 150).valorActual(), 0.001);
    }

    @Test
    void conUnaAccionValeElValorUnitario() {
        assertEquals(150, new InversionEnAcciones("YPF", 1, 150).valorActual(), 0.001);
    }

    @Test
    void conVariasAccionesMultiplica() {
        assertEquals(1500, new InversionEnAcciones("YPF", 10, 150).valorActual(), 0.001);
    }

    @Test
    void conValorUnitarioCeroValeCero() {
        assertEquals(0, new InversionEnAcciones("YPF", 10, 0).valorActual(), 0.001);
    }
}
