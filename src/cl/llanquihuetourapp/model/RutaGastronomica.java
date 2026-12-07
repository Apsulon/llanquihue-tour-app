package cl.llanquihuetourapp.model;

public class RutaGastronomica extends ServicioTuristico{

    private final int numeroDeParadas;

    public RutaGastronomica () {
        this.numeroDeParadas = 0;
    }

    public RutaGastronomica(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    @Override
    public String toString() {
        return  "RutaGastronomica{" +
                "nombre='" + getNombre() + '\'' +
                ", duracionHoras=" + getDuracionHoras() +
                ", numeroDeParadas=" + numeroDeParadas +
                '}';
    }

    @Override
    public void mostrarInformacion(){
        System.out.println("\n= = = RutaGastronomica = = =");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Duracion: " + getDuracionHoras());
        System.out.println("Numero de paradas: " + getNumeroDeParadas());
    }
}
