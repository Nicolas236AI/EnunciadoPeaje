package co.edu.uniquindio.poo.model;
import java.time.LocalDate;
import java.util.List;

public record Conductor(String nombre, String apellidos, int cc, LocalDate fechaNacimiento, List<Vehiculo> vehiculosAsignados) {
    public void agregarVehiculo(Vehiculo vehiculo) {
        this.vehiculosAsignados.add(vehiculo);
    }

    }

