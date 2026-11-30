package cl.llanquihuetourapp.model;

public class PaseoLacustre extends ServicioTuristico{

    private final String tipoEmbarcacion;

    public PaseoLacustre(){
        this.tipoEmbarcacion = "Sin Embarcacion";
    }

    public PaseoLacustre(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    @Override
    public String toString() {
        return "PaseoLacustre{" +
                "nombre='" + getNombre() + '\'' +
                ", duracionHoras=" + getDuracionHoras() +
                ", tipoEmbarcacion=" + tipoEmbarcacion +
                '}';
    }
}
