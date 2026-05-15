package co.edu.uniquindio.poo.model;

import java.util.ArrayList;

public class Empresa {
    private String nombre;
    String direccion;
    private ArrayList<Conductor> listaConductores;
    private ArrayList<Vehiculo> listaVehiculos;
    private ArrayList<registroPeaje> listaRegistros;
    private ArrayList<Recaudador> listaRecaudadores;
    private ArrayList<EstacionPeaje> listaEstaciones;

    public Empresa(String nombre) {
        this.nombre = nombre;
        listaEstaciones = new ArrayList<>();
        listaRecaudadores = new ArrayList<>();
        listaConductores=new ArrayList<>();
        listaRegistros=new ArrayList<>();
        listaVehiculos=new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public ArrayList<Conductor> getListaConductores() {
        return listaConductores;
    }

    public void setListaConductores(ArrayList<Conductor> listaConductores) {
        this.listaConductores = listaConductores;
    }

    public ArrayList<Vehiculo> getListaVehiculos() {
        return listaVehiculos;
    }

    public void setListaVehiculos(ArrayList<Vehiculo> listaVehiculos) {
        this.listaVehiculos = listaVehiculos;
    }

    public ArrayList<registroPeaje> getListaRegistros() {
        return listaRegistros;
    }

    public void setListaRegistros(ArrayList<registroPeaje> listaRegistros) {
        this.listaRegistros = listaRegistros;
    }

    public ArrayList<Recaudador> getListaRecaudadores() {
        return listaRecaudadores;
    }

    public void setListaRecaudadores(ArrayList<Recaudador> listaRecaudadores) {
        this.listaRecaudadores = listaRecaudadores;
    }

    public ArrayList<EstacionPeaje> getListaEstaciones() {
        return listaEstaciones;
    }

    public void setListaEstaciones(ArrayList<EstacionPeaje> listaEstaciones) {
        this.listaEstaciones = listaEstaciones;
    }

    //crud estacionPeaje
    public void agregarEstacion(EstacionPeaje estacion) {

        listaEstaciones.add(estacion);
    }

    public EstacionPeaje buscarEstacion(String nombre) {

        for (EstacionPeaje estacion : listaEstaciones) {

            if (estacion.getNombre().equalsIgnoreCase(nombre)) {
                return estacion;
            }
        }

        return null;
    }

    public boolean actualizarEstacion(String nombre, EstacionPeaje nuevaEstacion) {

        EstacionPeaje encontrada = buscarEstacion(nombre);

        if (encontrada != null) {
            int indice = listaEstaciones.indexOf(encontrada);
            listaEstaciones.set(indice, nuevaEstacion);
            return true;
        }
        return false;
    }

    public boolean eliminarEstacion(String nombre) {

        EstacionPeaje encontrada = buscarEstacion(nombre);
        if (encontrada != null) {
            listaEstaciones.remove(encontrada);
            return true;
        }
        return false;
    }

    //Crud  recaudador

    public void agregarRecaudador(Recaudador recaudador) {
        listaRecaudadores.add(recaudador);
    }

    public Recaudador buscarRecaudador(String documento) {

        for (Recaudador recaudador : listaRecaudadores) {
            if (recaudador.getDocumento().equalsIgnoreCase(documento)) {
                return recaudador;
            }
        }
        return null;
    }

    public boolean actualizarRecaudador(String documento,
                                        Recaudador nuevo) {
        Recaudador encontrado = buscarRecaudador(documento);

        if (encontrado != null) {
            int indice = listaRecaudadores.indexOf(encontrado);
            listaRecaudadores.set(indice, nuevo);
            return true;
        }

        return false;
    }

    public boolean eliminarRecaudador(String documento) {

        Recaudador encontrado = buscarRecaudador(documento);
        if (encontrado != null) {
            listaRecaudadores.remove(encontrado);
            return true;
        }
        return false;
    }


    public double calcularTotalRecaudado() {

        double total = 0;

        for (EstacionPeaje estacion : listaEstaciones) {
            total += estacion.getValorTotal();
        }
        return total;
    }

    public ArrayList<registroPeaje> obtenerRegistros() {

        ArrayList<registroPeaje> registros = new ArrayList<>();
        for (EstacionPeaje estacion : listaEstaciones) {
            registros.addAll(estacion.getRegistros());
        }
        return registros;
    }

    public ArrayList<Camion> obtenerCamionesPesados() {

        ArrayList<Camion> camiones = new ArrayList<>();

        for (registroPeaje registro : obtenerRegistros()) {

            Vehiculo vehiculo = registro.getVehiculo();
            if (vehiculo instanceof Camion camion) {
                if (camion.getCapacidadCarga() > 10 && camion.getPeajesPagados() > 5) {
                    if (!camiones.contains(camion)) {
                        camiones.add(camion);
                    }
                }
            }
        }
        return camiones;
    }
    public void registrarConductor(Conductor conductor) {
        listaConductores.add(conductor);
    }

    public void registrarPago(Vehiculo vehiculo, Cobrable entidadCobradora) {
        double valorCobrado = entidadCobradora.cobrarPeaje(vehiculo);
        if (entidadCobradora instanceof EstacionPeaje) {
            EstacionPeaje estacion = (EstacionPeaje) entidadCobradora;

            int ultimoIndex = estacion.getRegistros().size() - 1;
            registroPeaje ultimoRegistro = estacion.getRegistros().get(ultimoIndex);
            listaRegistros.add(ultimoRegistro);
        }

    }
    public double calcularTotalPago() {
        double total = 0;
        for (registroPeaje registro : listaRegistros) {
            total += registro.getValorCobrado();
        }
        return total;
    }

}
