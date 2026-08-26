package proyectointegrador;

/**
 *
 * @author dgr
 * @author lagm
 */

import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.ArrayList; // SE AGREGA import
import java.util.List;      // SE AGREGA import


public class ProyectoIntegrador {
    
    //Método main()
    public static void main(String[] args) {

        //Declaración/Creación de objetos
        Scanner sc = new Scanner(System.in); //Instancia de Scanner para captura de datos
        ControlEscolar sistema = new ControlEscolar(); //Instancia de sistema de control escolar
        
        // REGISTRO DE PROFESORES (Etapa 3 pide 3 profesores)
        System.out.println("REGISTRO DE PROFESORES \nProporciona los datos de tres profesores:");
        for (int i = 1; i <= 3; i++) { // Se cambió a 3
            System.out.println("Profesor " + i + ":");
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Apellido: ");
            String apellido = sc.nextLine();   
            //Lamada al método leerSexo() para validación de datos
            System.out.print("Sexo (H/M): ");
            String sexo = Persona.leerSexo(sc);
            //Lamada al método leerEdad() para validación de datos
            System.out.print("Edad: ");
            int edad = Persona.leerEdad(sc);
            System.out.print("Título: ");
            String titulo = sc.nextLine();
            System.out.print("Cédula profesional: ");
            String cedula = sc.nextLine();
          
            sistema.agregarProfesor(new Profesor(nombre, apellido, edad, sexo, titulo, cedula));
            limpiarPantalla();
        }

        // REGISTRO DE MATERIAS (Etapa 3 pide 4 materias)
        System.out.println("\nREGISTRO DE MATERIAS \nIntroduce los datos para 4 materias:");
        for (int i = 1; i <= 4; i++) { // Se cambió a 4
            System.out.println("Materia " + i + ":");
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            int creditos;
            //Validación para verificar que entrada de créditos sea entero
            while (true) {
                try {
                    System.out.print("Créditos: ");
                    creditos = sc.nextInt();
                    sc.nextLine();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Los créditos deben ser un número entero. Intente nuevamente.");
                    sc.nextLine();
                }
            }
            
            System.out.println("Profesores disponibles:");
            for (Profesor p : sistema.getProfesores()) {
                if (p != null) {
                    System.out.println(p.getIdProfesor() + " - " + p.getNombre() + " " + p.getApellido());
                }
            }

            System.out.print("Ingrese el ID del profesor que impartirá la materia: ");
            String idProf = sc.nextLine();
            Profesor profesor = sistema.buscarProfesorPorID(idProf);
            
            sistema.agregarMateria(new Materia(nombre, creditos, profesor));
            limpiarPantalla();
        }

        // REGISTRO DE ALUMNOS (Etapa 3 pide 3 alumnos y 2 materias asignadas por alumno)
        System.out.println("\nREGISTRO DE ALUMNOS \nIntroduce los Datos de 3 alumnos");
        for (int i = 1; i <= 3; i++) { // Se cambió a 3
            System.out.println("Alumno " + i + ":");
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Apellido: ");
            String apellido = sc.nextLine();
            System.out.print("Número de control escolar: ");
            String noControlEscolar = sc.nextLine();
            //Lamada al método leerEdad() para validación de datos
            System.out.print("Edad: ");
            int edad = Persona.leerEdad(sc);
            //Lamada al método leerSexo() para validación de datos
            System.out.print("Sexo (H/M): ");
            String sexo = Persona.leerSexo(sc); 

            int semestre;
            //Validación para verificar que entrada de semestre sea entero
            while (true) {
                try {
                    System.out.print("Semestre: ");
                    semestre = sc.nextInt();
                    sc.nextLine();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("El semestre debe ser un número entero. Intente nuevamente.");
                    sc.nextLine();
                }
            }
            
            System.out.println("Materias disponibles:");
            for (Materia m : sistema.getMaterias()) {
                if (m != null) {
                    System.out.println(m.getIdMateria() + " - " + m.getNombre());
                }
            }

            System.out.print("Ingrese los IDs de las 2 materias asignadas (ej. M1 M2): ");
            String[] idsMaterias = sc.nextLine().split(" ");
            
            // Colección List para almacenar las materias asignadas al alumno
            List<Materia> materiasAlumno = new ArrayList<>();
            for (String id : idsMaterias) {
                Materia m = sistema.buscarMateriaPorID(id);
                if (m != null) {
                    materiasAlumno.add(m);
                }
            }
            sistema.agregarAlumno(new Alumno(nombre, apellido, noControlEscolar, edad, sexo, semestre, materiasAlumno));
            limpiarPantalla();
        }

        // MENÚ DE CONSULTA
        int opcion = 0;
        while (opcion != 4) {
            limpiarPantalla();
            System.out.println("\nCONSULTA DE REGISTROS");
            System.out.println("1. Visualizar profesor");
            System.out.println("2. Visualizar materia");
            System.out.println("3. Visualizar alumno");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
         
            String entrada = sc.nextLine();
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Opción inválida. Debe ingresar un número entre 1 y 4.");
                continue;
            }
            if (opcion == 4) {
                 break;
            }
            
            switch (opcion) {
                case 1:
                    System.out.print("Ingrese ID del profesor en la forma P\"+numero\": ");
                    Profesor p = sistema.buscarProfesorPorID(sc.nextLine());
                    if (p != null) {
                        System.out.println("\nID: " + p.getIdProfesor());
                        System.out.println("Nombre: " + p.getNombre());
                        System.out.println("Apellido: " + p.getApellido());
                        System.out.println("Sexo: " + p.getSexo());
                        System.out.println("Edad: " + p.getEdad());
                        System.out.println("Título: " + p.getTitulo());
                        System.out.println("Cédula: " + p.getCedulaProfesional());
                    } else {
                        System.out.println("Profesor no encontrado.");
                    }
                    pausar(sc);
                    break;

                case 2:
                    System.out.print("Ingrese ID de la materia en la forma M\"+numero\": ");
                    Materia m = sistema.buscarMateriaPorID(sc.nextLine());

                    if (m != null) {
                        System.out.println("\nID: " + m.getIdMateria());
                        System.out.println("Nombre: " + m.getNombre());
                        System.out.println("Créditos: " + m.getNumeroCreditos());

                        if (m.getProfesor() != null) {
                            System.out.println("Profesor: " + m.getProfesor().getNombre());
                        } else {
                            System.out.println("Profesor: (no asignado)");
                        }

                    } else {
                        System.out.println("Materia no encontrada.");
                    }
                    pausar(sc);
                    break;

                case 3:
                    System.out.print("Ingrese ID del alumno en la forma A\"+numero\": ");
                    Alumno a = sistema.buscarAlumnoPorID(sc.nextLine());
                    if (a != null) {
                        System.out.println("\nID: " + a.getIdAlumno());
                        System.out.println("Nombre: " + a.getNombre());
                        System.out.println("Apellido: " + a.getApellido());
                        System.out.println("Edad: " + a.getEdad());
                        System.out.println("Sexo: " + a.getSexo());
                        System.out.println("Materias inscritas:");

                        for (Materia mat : a.getMaterias()) {
                            if (mat != null) {
                                System.out.println(mat.getIdMateria() + " - " + mat.getNombre());
                            }
                        }
                    } else {
                        System.out.println("Alumno no encontrado.");
                    }
                    pausar(sc);
                    break;

                default:
                    System.out.println("Opción incorrecta. Por favor elija una opción válida.");
                    pausar(sc);
                    break;
            }
        }

        sc.close();
    }
    //Limpiador de pantalla
    public static void limpiarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    
    //Pausa entre cada ejecución
    public static void pausar(Scanner sc) {
        System.out.println("\nPresione ENTER para continuar...");
        sc.nextLine();
    }
}