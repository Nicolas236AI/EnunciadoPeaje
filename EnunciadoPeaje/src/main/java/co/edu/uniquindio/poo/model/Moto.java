package co.edu.uniquindio.poo.model;

public class Moto extends Vehiculo{
    private int cilindraje;
    public Moto(String placa,int peajesPagados, int cilindraje) {
        super(placa,peajesPagados);
        this.cilindraje = cilindraje;
        this.peajesPagados=peajesPagados;
    }
    @Override
    public double calcularPeaje() {
        double tarifa = 5000;
        if (cilindraje > 200) {
            tarifa += 2000;
        }
        return tarifa;
    }
}

