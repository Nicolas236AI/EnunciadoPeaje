package co.edu.uniquindio.poo.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class EstacionPeaje implements Cobrable {
    private String nombre;
    private Departamento departamento;
    private double valorTotal;
    private ArrayList<registroPeaje> registros;

    public EstacionPeaje(String nombre, Departamento departamento,double valorTotal) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.valorTotal = valorTotal;
        this.registros = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public ArrayList<registroPeaje> getRegistros() {
        return registros;
    }

    @Override
    public double cobrarPeaje(Vehiculo vehiculo) {

        double valor = vehiculo.calcularPeaje();
        valorTotal += valor;
        vehiculo.incrementarPeajes();
        registros.add(new registroPeaje(vehiculo, this, valor, LocalDate.now(), LocalTime.now())
        );
        return valor;
    }
    @Override
    public String getNombreEntidad() {
        return nombre;
    }
}




