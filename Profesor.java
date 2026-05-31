public class Profesor extends Persona {
    private String codigo;
    private String especialidad;

    public Profesor(String codigo, String nombre,
            String apellido, String especialidad) {

        super(nombre, apellido);
        this.codigo = codigo;
        this.especialidad = especialidad;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + getNombre() + " " + getApellido());
        System.out.println("Especialidad: " + especialidad);
    }
}