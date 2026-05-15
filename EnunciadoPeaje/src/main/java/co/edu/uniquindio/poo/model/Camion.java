package co.edu.uniquindio.poo.model;
public class Camion extends Vehiculo {
     private int ejes;
     private double capacidadCarga;

        public Camion(String placa, int peajesPagados,int ejes, double capacidadCarga) {
            super(placa,peajesPagados);
            this.ejes = ejes;
            this.capacidadCarga = capacidadCarga;
            this.peajesPagados=peajesPagados;
        }

    public int getEjes() {
        return ejes;
    }

    public void setEjes(int ejes) {
        this.ejes = ejes;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    @Override
        public double calcularPeaje() {

            double tarifa = ejes * 7000;

            if (capacidadCarga > 10) {
                tarifa += tarifa * 0.10;
            }

            return tarifa;
        }

        public double getCapacidadCarga() {
            return capacidadCarga;
        }
    }

