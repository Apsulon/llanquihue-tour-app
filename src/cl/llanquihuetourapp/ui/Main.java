package cl.llanquihuetourapp.ui;

import cl.llanquihuetourapp.data.GestorDatos;
import cl.llanquihuetourapp.data.GestorEntidades;
import cl.llanquihuetourapp.data.GestorServicios;
import cl.llanquihuetourapp.model.Tour;
import cl.llanquihuetourapp.service.GestorColecciones;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Path ruta = Path.of("src/resources/tours.txt");
        GestorDatos gestor = new GestorDatos();

        try {
            ArrayList<Tour> listaDeTours = gestor.cargarTours(ruta);
            System.out.println("----- CATALOGO DE TOURS -----");
            System.out.println("TOURS CARGADOS: " + listaDeTours.size());

            System.out.println("\n---Todos los Tours---");
            for (Tour tour : listaDeTours) {
                System.out.println(tour);
            }

            //- - - Herencia y Sobrescritura - - -
            GestorServicios servicios = new GestorServicios();
            servicios.crearServicios();

            //- - - Colecciones - - -
            GestorColecciones gestorColecciones = new GestorColecciones();

            //Stack
            System.out.println("\n ===== HISTORIAL (STACK) =====");
            gestorColecciones.historialTours(listaDeTours);

            //HashMap
            System.out.println("\n ===== BUSCAR POR NOMBRE (HASHMAP) =====");
            gestorColecciones.buscarTour(listaDeTours);

            System.out.println("\n--- TOURS CON PRECIO MAYOR A 25000 ---");

            Boolean hayPreciosAltos = false;

            for (Tour tour : listaDeTours){
                if (tour.getPrecio() > 25000){
                    System.out.println(tour);
                    hayPreciosAltos = true;
                }
            }

            if (!hayPreciosAltos){
                System.out.println("No se encontraron precios altos");
            }

            System.out.println("\n ===== GESTION DE ENTIDADES =====  (semana 8)");

            GestorEntidades  gestorEntidades = new GestorEntidades();
            gestorEntidades.mostrarLista();



        }catch (IOException e) {
            System.err.println("No se pudo leer el archivo" + ruta.toAbsolutePath());
            System.err.println("Detalle: " + e.getMessage());
        }

        GestorEntidades gestorEntidades = new GestorEntidades();

        VentanaPrincipal ventana = new VentanaPrincipal(gestorEntidades);
        ventana.iniciar();

    }
}