package co.edu.uniquindio.poo.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class registroPeaje {
    Vehiculo vehiculo;
    Cobrable entidad;
    double valorCobrado;
    LocalDate fechaCobro;
    LocalTime horaCobro;

    public registroPeaje(Vehiculo vehiculo, Cobrable entidad, double valorCobrado, LocalDate fechaCobro, LocalTime horaCobro) {
        this.vehiculo = vehiculo;
        this.entidad = entidad;
        this.valorCobrado = valorCobrado;
        this.fechaCobro = fechaCobro;
        this.horaCobro = horaCobro;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Cobrable getEntidad() {
        return entidad;
    }

    public void setEntidad(Cobrable entidad) {
        this.entidad = entidad;
    }

    public double getValorCobrado() {
        return valorCobrado;
    }

    public void setValorCobrado(double valorCobrado) {
        this.valorCobrado = valorCobrado;
    }

    public LocalDate getFechaCobro() {
        return fechaCobro;
    }

    public void setFechaCobro(LocalDate fechaCobro) {
        this.fechaCobro = fechaCobro;
    }

    public LocalTime getHoraCobro() {
        return horaCobro;
    }

    public void setHoraCobro(LocalTime horaCobro) {
        this.horaCobro = horaCobro;
    }
}
