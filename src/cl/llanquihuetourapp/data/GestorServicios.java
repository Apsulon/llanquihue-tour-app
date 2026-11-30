package cl.llanquihuetourapp.data;

import cl.llanquihuetourapp.model.ExcursionCultural;
import cl.llanquihuetourapp.model.PaseoLacustre;
import cl.llanquihuetourapp.model.RutaGastronomica;

public class GestorServicios {

    public void crearServicios(){

        RutaGastronomica ruta1 = new RutaGastronomica("Ruta Parrillas del Sur", 2,3);
        PaseoLacustre paseo1 = new PaseoLacustre("Paseo en Kayak Rio Maullin", 1, "kayak");
        ExcursionCultural excursion1 = new ExcursionCultural("Excursion Frutillar", 2,"Museo Colonial Alemán de Frutillar");
        RutaGastronomica ruta2 = new RutaGastronomica("Ruta Vinos del Sur", 2,2);
        PaseoLacustre paseo2 = new PaseoLacustre("Paseo en Catamaran", 1, "Catamaran");
        ExcursionCultural excursion2 = new ExcursionCultural("Excursion Teatro del Lago", 2,"Teatro del lago de Frutillar");



        System.out.println("\n= = = NUEVA INFORMACION DE TOURS = = = ");
        System.out.println("\n" +ruta1);
        System.out.println(ruta2);
        System.out.println(paseo1);
        System.out.println(paseo2);
        System.out.println(excursion1);
        System.out.println(excursion2);

    }

}
