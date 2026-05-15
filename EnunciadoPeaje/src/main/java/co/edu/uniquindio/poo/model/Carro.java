package co.edu.uniquindio.poo.model;

public class Carro extends Vehiculo {
    private boolean electrico;
    private boolean servicioPublico;

    public Carro(boolean electrico, String placa, int peajesPagados, boolean servicioPublico) {
        super(placa, peajesPagados);
        this.electrico = electrico;
        this.servicioPublico = servicioPublico;
        this.placa = placa;
        this.peajesPagados = peajesPagados;
    }

        @Override
        public double calcularPeaje () {
            double tarifa = 10000;
            if (electrico) {
                tarifa -= tarifa * 0.20;
            }

            if (servicioPublico) {
                tarifa += tarifa * 0.15;
            }

            return tarifa;
        }
    }

