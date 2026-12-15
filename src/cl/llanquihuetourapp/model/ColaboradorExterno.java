package cl.llanquihuetourapp.model;

public class ColaboradorExterno extends Persona implements Registrable {

    private String empresa;
    private String servicio;

    public ColaboradorExterno(String nombre, String telefono, String empresa, String servicio) {
        super(nombre, telefono);
        this.empresa = empresa;
        this.servicio = servicio;
    }

    public void mostrarResumen(){
        System.out.println("Colaborador Externo: " + getNombre() + " | Telefono: "  + getTelefono() + " | Empresa: " + empresa + " | Servicio: " + servicio);
    }

}
