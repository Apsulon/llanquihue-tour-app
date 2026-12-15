package cl.llanquihuetourapp.data;

import cl.llanquihuetourapp.model.Guia;
import cl.llanquihuetourapp.model.ColaboradorExterno;
import cl.llanquihuetourapp.model.Registrable;
import cl.llanquihuetourapp.model.Transporte;

import java.util.ArrayList;
import java.util.List;

public class GestorEntidades {

    private List <Registrable> entidades = new ArrayList <>();

    public void agregar (Registrable listaRegistros){
        entidades.add(listaRegistros);
    }

    public void mostrarLista(){
        for (Registrable listaRegistros : entidades){
            listaRegistros.mostrarResumen();

            if (listaRegistros instanceof Guia) {
                System.out.println(": Es un Guia Turistico");
            } else if (listaRegistros instanceof Transporte) {
                System.out.println(": Es un Transporte");
            } else if (listaRegistros instanceof ColaboradorExterno) {
                System.out.println(": Es un Colaborador Externo");
            }
        }
    }
}
