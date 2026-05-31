import java.util.ArrayList;

public class SistemaAcademico {
    ArrayList<Estudiante> estudiantes = new ArrayList<>();
    ArrayList<Profesor> profesores = new ArrayList<>();
    ArrayList<Materia> materias = new ArrayList<>();

    public void agregarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    public void agregarProfesor(Profesor p) {
        profesores.add(p);
    }

    public void agregarMateria(Materia m) {
        materias.add(m);
    }

    public Estudiante buscarEstudiante(String matricula) {
        for (Estudiante e : estudiantes) {

            if (e.getMatricula().equalsIgnoreCase(matricula)) {
                return e;
            }
        }

        return null;
    }

    public Materia buscarMateria(String codigo) {
        for (Materia m : materias) {

            if (m.getCodigo().equalsIgnoreCase(codigo)) {
                return m;
            }
        }

        return null;
    }

    public void mostrarEstudiantes() {
        for (Estudiante e : estudiantes) {
            e.mostrarInformacion();
            System.out.println("--------------------");
        }
    }

    public void mostrarMaterias() {
        for (Materia m : materias) {
            System.out.println(m);
        }
    }

    public void mostrarPromedios() {
        for (Estudiante e : estudiantes) {
            double promedio = e.calcularPromedio();
            System.out.println(
                    e.getNombre() + " "
                            + e.getApellido()
                            + " -> "
                            + promedio);
            if (promedio >= 70) {
                System.out.println("Aprobado");
            } else {
                System.out.println("Reprobado");
            }
        }
    }
}