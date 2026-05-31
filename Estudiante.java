import java.util.ArrayList;

public class Estudiante extends Persona {

    private String matricula;
    private int edad;
    private String carrera;
    private String fechaInscripcion;
    private ArrayList<Materia> materias;
    private ArrayList<Double> calificaciones;

    public Estudiante(String matricula, String nombre, String apellido,
            int edad, String carrera, String fechaInscripcion) {

        super(nombre, apellido);
        this.matricula = matricula;
        this.edad = edad;
        this.carrera = carrera;
        this.fechaInscripcion = fechaInscripcion;
        materias = new ArrayList<>();
        calificaciones = new ArrayList<>();
    }

    public String getMatricula() {
        return matricula;
    }

    public ArrayList<Materia> getMaterias() {
        return materias;
    }

    public void agregarMateria(Materia materia) {
        materias.add(materia);
    }

    public void agregarCalificacion(double nota) {
        calificaciones.add(nota);
    }

    public double calcularPromedio() {

        if (calificaciones.isEmpty()) {
            return 0;
        }

        double suma = 0;

        for (double nota : calificaciones) {
            suma += nota;
        }

        return suma / calificaciones.size();
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Matricula: " + matricula);
        System.out.println("Nombre: " + getNombre() + " " + getApellido());
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Fecha Inscripcion: " + fechaInscripcion);
    }
}