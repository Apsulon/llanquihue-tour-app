package cl.llanquihuetourapp.model;

public class ExcursionCultural extends ServicioTuristico{

    private final String lugarHistorico;

    public ExcursionCultural () {
        this.lugarHistorico = "Sin lugar";
    }

    public ExcursionCultural(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    @Override
    public String toString() {
        return "ExcursionCultural{" +
                "nombre='" + getNombre() + '\'' +
                ", duracionHoras=" + getDuracionHoras() +
                ", lugarHistorico=" + lugarHistorico +
                '}';
    }
}
