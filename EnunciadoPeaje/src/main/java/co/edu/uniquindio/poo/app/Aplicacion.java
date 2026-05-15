package co.edu.uniquindio.poo.app;

import co.edu.uniquindio.poo.model.*;
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Aplicacion {
    public static void main(String[] args) {
        Empresa empresa = new Empresa("Peajes del Quindío");

        EstacionPeaje estacion1 = new EstacionPeaje("Peaje Central", Departamento.QUINDIO, 0);
        empresa.agregarEstacion(estacion1);

        String menu = "---MENÚ EMPRESA PEAJES ---\n" +
                "1. Agregar Estación\n" +
                "2. Registrar Conductor\n" +
                "3. Agregar Recaudador\n" +
                "4. REGISTRAR VEHÍCULO (Carro, Moto, Camión)\n" +
                "5. Registrar Pago de Vehículo\n" +
                "6. Calcular Total Pago\n" +
                "7. Ver Camiones Pesados (>10t)\n" +
                "8. Salir\n\n" +
                "Elija una opción:";

        boolean salir = false;

        while (!salir) {
            String entrada = JOptionPane.showInputDialog(null, menu, "Sistema de Peajes", JOptionPane.QUESTION_MESSAGE);
            if (entrada == null) break;

            try {
                int opcion = Integer.parseInt(entrada);
                switch (opcion) {
                    case 1:
                        String nEst = JOptionPane.showInputDialog("Nombre de la estación:");
                        empresa.agregarEstacion(new EstacionPeaje(nEst, Departamento.QUINDIO, 0));
                        break;

                    case 4:
                        String[] tipos = {"Carro", "Moto", "Camión"};
                        String t = (String) JOptionPane.showInputDialog(null, "Tipo:", "Registro", 3, null, tipos, tipos[0]);
                        if (t == null) break;
                        String placa = JOptionPane.showInputDialog("Placa:");

                        if (t.equals("Camión")) {
                            double cap = Double.parseDouble(JOptionPane.showInputDialog("Capacidad carga (>10 para el reporte):"));
                            Camion c = new Camion(placa, 6, 2, cap);
                            empresa.getListaVehiculos().add(c);

                            empresa.registrarPago(c, estacion1);

                            JOptionPane.showMessageDialog(null, "Camión registrado y pago inicial generado en 'Peaje Central'.");
                        } else {
                            if(t.equals("Carro")) empresa.getListaVehiculos().add(new Carro(false, placa, 0, false));
                            else empresa.getListaVehiculos().add(new Moto(placa, 0, 150));
                            JOptionPane.showMessageDialog(null, t + " registrado.");
                        }
                        break;

                    case 5: // PAGO MANUAL
                        String p = JOptionPane.showInputDialog("Placa:");
                        Vehiculo vEncontrado = null;
                        for(Vehiculo v : empresa.getListaVehiculos()) {
                            if(v.getPlaca().equalsIgnoreCase(p)) vEncontrado = v;
                        }
                        if (vEncontrado != null) {
                            empresa.registrarPago(vEncontrado, estacion1);
                            JOptionPane.showMessageDialog(null, "Pago registrado.");
                        }
                        break;

                    case 7:
                        ArrayList<Camion> cams = empresa.obtenerCamionesPesados();
                        if (cams.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "No hay camiones en la lista de registros con >10t y >5 peajes.");
                        } else {
                            StringBuilder sb = new StringBuilder("Camiones Pesados Encontrados:\n");
                            for (Camion c : cams) {
                                sb.append("- Placa: ").append(c.getPlaca()).append(" | Carga: ").append(c.getCapacidadCarga()).append("t\n");
                            }
                            JOptionPane.showMessageDialog(null, sb.toString());
                        }
                        break;

                    case 8: salir = true; break;
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        }
    }
}