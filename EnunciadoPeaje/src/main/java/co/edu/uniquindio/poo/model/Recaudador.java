package co.edu.uniquindio.poo.model;

public class Recaudador implements Cobrable {
    private String nombre;
    private String apellidos;
    private String documento;
    private double sueldoMensual;
    private EstacionPeaje estacion;

    public Recaudador(String nombre, String apellidos, String documento, double sueldoMensual, EstacionPeaje estacion) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.documento = documento;
        this.sueldoMensual = sueldoMensual;
        this.estacion = estacion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getDocumento() {
        return documento;
    }

    public double getSueldoMensual() {
        return sueldoMensual;
    }

    public EstacionPeaje getEstacion() {
        return estacion;
    }

    @Override
    public double cobrarPeaje(Vehiculo vehiculo) {

        return estacion.cobrarPeaje(vehiculo);
    }

    @Override
    public String getNombreEntidad() {
        return nombre;
    }
}
