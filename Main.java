import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        SistemaAcademico sistema = new SistemaAcademico();
        int opcion;

        do {

            System.out.println("\n===== SISTEMA DE GESTION ACADEMICA =====");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Registrar profesor");
            System.out.println("3. Registrar materia");
            System.out.println("4. Asignar materia");
            System.out.println("5. Registrar calificacion");
            System.out.println("6. Buscar estudiante");
            System.out.println("7. Mostrar estudiantes");
            System.out.println("8. Mostrar materias");
            System.out.println("9. Reporte de promedios");
            System.out.println("10. Salir");
            System.out.print("Opcion: ");

            opcion = leer.nextInt();
            leer.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Matricula: ");
                    String matricula = leer.nextLine();

                    System.out.print("Nombre: ");
                    String nombre = leer.nextLine();

                    System.out.print("Apellido: ");
                    String apellido = leer.nextLine();
                    System.out.print("Edad: ");
                    int edad = leer.nextInt();
                    leer.nextLine();
                    System.out.print("Carrera: ");
                    String carrera = leer.nextLine();
                    System.out.print("Fecha Inscripcion: ");
                    String fecha = leer.nextLine();
                    sistema.agregarEstudiante(
                            new Estudiante(
                                    matricula,
                                    nombre,
                                    apellido,
                                    edad,
                                    carrera,
                                    fecha));

                    break;

                case 2:

                    System.out.print("Codigo: ");
                    String codigoProfesor = leer.nextLine();
                    System.out.print("Nombre: ");
                    String nomProfesor = leer.nextLine();
                    System.out.print("Apellido: ");
                    String apeProfesor = leer.nextLine();
                    System.out.print("Especialidad: ");
                    String especialidad = leer.nextLine();
                    sistema.agregarProfesor(
                            new Profesor(
                                    codigoProfesor,
                                    nomProfesor,
                                    apeProfesor,
                                    especialidad));

                    break;

                case 3:

                    System.out.print("Codigo: ");
                    String codigoMateria = leer.nextLine();
                    System.out.print("Nombre materia: ");
                    String nombreMateria = leer.nextLine();
                    System.out.print("Creditos: ");
                    int creditos = leer.nextInt();
                    sistema.agregarMateria(
                            new Materia(
                                    codigoMateria,
                                    nombreMateria,
                                    creditos));

                    break;

                case 4:

                    System.out.print("Matricula estudiante: ");
                    String mat = leer.nextLine();

                    Estudiante est = sistema.buscarEstudiante(mat);

                    if (est != null) {

                        System.out.print("Codigo materia: ");
                        String codMat = leer.nextLine();

                        Materia materia = sistema.buscarMateria(codMat);

                        if (materia != null) {

                            est.agregarMateria(materia);
                            System.out.println("Materia asignada.");
                        }
                    }

                    break;

                case 5:

                    System.out.print("Matricula estudiante: ");
                    String matriculaNota = leer.nextLine();

                    Estudiante estudianteNota = sistema.buscarEstudiante(matriculaNota);

                    if (estudianteNota != null) {

                        System.out.print("Calificacion: ");
                        double nota = leer.nextDouble();

                        estudianteNota.agregarCalificacion(nota);
                    }

                    break;

                case 6:

                    System.out.print("Matricula: ");
                    String buscar = leer.nextLine();

                    Estudiante encontrado = sistema.buscarEstudiante(buscar);

                    if (encontrado != null) {
                        encontrado.mostrarInformacion();
                    } else {
                        System.out.println("No encontrado.");
                    }

                    break;

                case 7:
                    sistema.mostrarEstudiantes();
                    break;

                case 8:
                    sistema.mostrarMaterias();
                    break;

                case 9:
                    sistema.mostrarPromedios();
                    break;

                case 10:
                    System.out.println("Fin del sistema.");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 10);
        leer.close();
    }
}