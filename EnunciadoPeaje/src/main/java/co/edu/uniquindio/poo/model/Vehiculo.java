package co.edu.uniquindio.poo.model;

public abstract class Vehiculo {
    protected String placa;
    protected int peajesPagados;

    public Vehiculo(String placa,int peajesPagados) {
        this.placa = placa;
        this.peajesPagados = peajesPagados;
    }

    public String getPlaca() {
        return placa;
    }

    public int getPeajesPagados() {
        return peajesPagados;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setPeajesPagados(int peajesPagados) {
        this.peajesPagados = peajesPagados;
    }

    public abstract double calcularPeaje();

    public void incrementarPeajes() {
        peajesPagados++;
    }
}
