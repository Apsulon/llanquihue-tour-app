package cl.llanquihuetourapp.ui;

import cl.llanquihuetourapp.data.GestorEntidades;
import cl.llanquihuetourapp.model.ColaboradorExterno;
import cl.llanquihuetourapp.model.Guia;
import cl.llanquihuetourapp.model.Transporte;

import javax.swing.JOptionPane;

public class VentanaPrincipal {

    private GestorEntidades gestor;

    public VentanaPrincipal(GestorEntidades gestor) {
        this.gestor = gestor;
    }

    public void iniciar () {
        String [] opciones = {
                "Ingresar Guía",
                "Ingresar Transporte",
                "Ingresar Colaborador Externo",
                "Mostrar todas las entidades",
                "Salir"
        };

        while (true) {
            int opcion = JOptionPane.showOptionDialog(
                    null,
                    "Seleccione una opción",
                    "Llanquihue Tour",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]
            );

            if (opcion == 4 || opcion == JOptionPane.CLOSED_OPTION) {
                JOptionPane.showMessageDialog(null, "Programa finalizado");
                break;
            }

            if (opcion == 0) {
                ingresarGuia();
            } else if (opcion == 1) {
                ingresarTransporte();
            } else if (opcion == 2) {
                ingresarColaborador();
            } else if (opcion == 3) {
                System.out.println("\n===== ENTIDADES REGISTRADAS =====");
                gestor.mostrarLista();
                JOptionPane.showMessageDialog(
                        null,
                        "Las entidades se han mostrado en la consola.\nRevisa la salida del programa.",
                        "Entidades Registradas",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        }
    }

    private void ingresarGuia() {

        try {

            String nombre = JOptionPane.showInputDialog("Nombre del guía:");
            String telefono = JOptionPane.showInputDialog("Teléfono:");
            int años = Integer.parseInt(JOptionPane.showInputDialog("Años de experiencia:"));
            String especialidad = JOptionPane.showInputDialog("Especialidad:");

            Guia guia = new Guia(nombre, telefono, años, especialidad);

            gestor.agregar(guia);

            JOptionPane.showMessageDialog(null, "Guía agregado correctamente");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al ingresar el guía");
        }
    }

    private void ingresarTransporte() {

        try {

            String tipo = JOptionPane.showInputDialog("Tipo de transporte:");
            String empresa = JOptionPane.showInputDialog("Empresa:");
            int capacidad = Integer.parseInt(JOptionPane.showInputDialog("Capacidad:"));

            Transporte transporte = new Transporte (tipo, empresa, capacidad);
            gestor.agregar(transporte);

            JOptionPane.showMessageDialog(null, "Transporte agregado correctamente");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al ingresar el transporte");
        }
    }

    private void ingresarColaborador() {

        try {

            String nombre = JOptionPane.showInputDialog("Nombre del colaborador:");
            String telefono = JOptionPane.showInputDialog("Teléfono:");
            String empresa = JOptionPane.showInputDialog("Empresa:");
            String servicio = JOptionPane.showInputDialog("Servicio que presta:");

            ColaboradorExterno colaborador = new ColaboradorExterno(nombre, telefono, empresa, servicio);
            gestor.agregar(colaborador);

            JOptionPane.showMessageDialog(null, "Colaborador agregado correctamente");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al ingresar el colaborador");
        }
    }

}