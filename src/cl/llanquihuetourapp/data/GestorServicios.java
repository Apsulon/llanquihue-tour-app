package cl.llanquihuetourapp.data;

import cl.llanquihuetourapp.model.ServicioTuristico;
import cl.llanquihuetourapp.model.ExcursionCultural;
import cl.llanquihuetourapp.model.PaseoLacustre;
import cl.llanquihuetourapp.model.RutaGastronomica;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {

    public void crearServicios(){

        RutaGastronomica ruta1 = new RutaGastronomica("Ruta Parrillas del Sur", 2,3);
        PaseoLacustre paseo1 = new PaseoLacustre("Paseo en Kayak Rio Maullin", 1, "kayak");
        ExcursionCultural excursion1 = new ExcursionCultural("Excursion Frutillar", 2,"Museo Colonial Alemán de Frutillar");
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta Vinos del Sur", 2,2);
        PaseoLacustre paseo2 = new PaseoLacustre("Paseo en Catamaran", 1, "Catamaran");
        ExcursionCultural excursion2 = new ExcursionCultural("Excursion Teatro del Lago", 2,"Teatro del lago de Frutillar");

        List<ServicioTuristico> ListaServicios = new ArrayList<>();

        ListaServicios.add(ruta1);
        ListaServicios.add(ruta2);
        ListaServicios.add(paseo1);
        ListaServicios.add(paseo2);
        ListaServicios.add(excursion1);
        ListaServicios.add(excursion2);

        for (ServicioTuristico servicio : ListaServicios) {
            servicio.mostrarInformacion();
        }

        System.out.println("\n= = = NUEVA INFORMACION DE TOURS = = = (Clase 6)");
        System.out.println("\n" +ruta1);

    }

}
