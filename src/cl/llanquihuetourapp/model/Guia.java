package cl.llanquihuetourapp.model;

public class Guia extends Persona implements Registrable {

    private int añosExperiencia;
    private String especialidad;


    public Guia(String nombre, String telefono, int añosExperiencia, String especialidad) {
        super(nombre, telefono);
        this.añosExperiencia = añosExperiencia;
        this.especialidad = especialidad;
    }

    public int getAñosExperiencia() {
        return añosExperiencia;
    }

    public void setAñosExperiencia (int añosExperiencia){
        if (añosExperiencia < 0) {
            throw new IllegalArgumentException("Los años de experiencia deben ser igual o mayor a 0");
        }
        this.añosExperiencia = añosExperiencia;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad (String especialidad){
        if (especialidad == null || especialidad.isBlank()){
            throw new IllegalArgumentException("La especialidad del guia no puede estar vacia");
        }
        this.especialidad = especialidad.trim();
    }

    @Override
    public String toString() {
        return "Guia{" +
                "nombre='" + getNombre() + '\'' +
                ", telefono='" + getTelefono() + '\'' +
                ", añosExperiencia=" + añosExperiencia +
                ", especialidad='" + especialidad + '\'' +
                '}';
    }

    @Override
    public  void mostrarResumen() {
        System.out.println("Guia: " + getNombre() + " | Telefono: " + getTelefono() + " | Experiencia: " + añosExperiencia + " años | Especialidad: " + especialidad);
    }

}
