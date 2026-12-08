package ar.edu.unlp.info.oo1.ejercicio15;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class PlazoFijoTest {

    private PlazoFijo plazoDeHace(int dias, double monto, double porcentaje) {
        return new PlazoFijo(LocalDate.now().minusDays(dias), monto, porcentaje);
    }

    @Test
    void constituidoHoyNoGeneraInteres() {
        assertEquals(1000, plazoDeHace(0, 1000, 1).valorActual(), 0.001);
    }

    @Test
    void constituidoAyerGeneraUnDiaDeInteres() {
        assertEquals(1010, plazoDeHace(1, 1000, 1).valorActual(), 0.001);
    }

    @Test
    void conVariosDiasAcumulaInteresSimple() {
        assertEquals(1300, plazoDeHace(30, 1000, 1).valorActual(), 0.001);
    }

    @Test
    void conInteresCeroConservaElMonto() {
        assertEquals(1000, plazoDeHace(30, 1000, 0).valorActual(), 0.001);
    }

    @Test
    void conMontoCeroValeCero() {
        assertEquals(0, plazoDeHace(30, 0, 1).valorActual(), 0.001);
    }
}
