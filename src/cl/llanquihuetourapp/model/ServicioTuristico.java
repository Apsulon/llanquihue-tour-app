package cl.llanquihuetourapp.model;

public class ServicioTuristico {

    private final String nombre;
    private final int duracionHoras;

    public ServicioTuristico () {
        this.nombre = "Sin nombre";
        this.duracionHoras = 0;
    }

    public ServicioTuristico(String nombre, int duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    @Override
    public String toString() {
        return "ServicioTuristico{" +
                "nombre='" + nombre + '\'' +
                ", duracionHoras=" + duracionHoras +
                '}';
    }

    public void mostrarInformacion(){
        System.out.println("Nombre: " + nombre);
        System.out.println("DuracionHoras: " + duracionHoras);
    }

}
