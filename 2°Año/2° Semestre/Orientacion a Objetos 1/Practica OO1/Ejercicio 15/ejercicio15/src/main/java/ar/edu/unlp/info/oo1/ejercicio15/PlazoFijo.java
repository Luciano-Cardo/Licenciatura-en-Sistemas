package ar.edu.unlp.info.oo1.ejercicio15;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PlazoFijo implements Inversion {
	
    private LocalDate fechaDeConstitucion;
    private double montoDepositado;
    private double porcentajeDeInteresDiario;

    public PlazoFijo(LocalDate fechaDeConstitucion, double montoDepositado,
            double porcentajeDeInteresDiario) {
        this.fechaDeConstitucion = fechaDeConstitucion;
        this.montoDepositado = montoDepositado;
        this.porcentajeDeInteresDiario = porcentajeDeInteresDiario;
    }

    @Override
    public double valorActual() {
        return this.montoDepositado + this.interesDiario() * this.diasTranscurridos();
    }

    private double interesDiario() {
        return this.montoDepositado * this.porcentajeDeInteresDiario / 100;
    }

    private long diasTranscurridos() {
        return ChronoUnit.DAYS.between(this.fechaDeConstitucion, LocalDate.now());
    }
    
}