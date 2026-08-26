package proyectointegrador;

import java.util.ArrayList; // SE AGREGA import
import java.util.List;      // SE AGREGA import

/**
 *
 * @author dgr
 * @author lagm
 */

public class ControlEscolar {

    // ATRIBUTOS
    //Declaración de Colecciones List
    private List<Alumno> alumnos;
    private List<Profesor> profesores;
    private List<Materia> materias;

    // Constructor
    public ControlEscolar() {
        alumnos = new ArrayList<>();
        profesores = new ArrayList<>();
        materias = new ArrayList<>();
    }

    // MÉTODOS
    //Método para agregar alumno
    public void agregarAlumno(Alumno alumno) {
        alumnos.add(alumno);
    }
    
    //Método para agregar profesor
    public void agregarProfesor(Profesor profesor) {
        profesores.add(profesor);
    }
    
    //Método para agregar materias
    public void agregarMateria(Materia materia) {
        materias.add(materia);
    }

    // Método Buscar profesor por ID
    public Profesor buscarProfesorPorID(String id) {
        for (Profesor p : profesores) {
            if (p.getIdProfesor().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    // Método Buscar materia por ID
    public Materia buscarMateriaPorID(String id) {
        for (Materia m : materias) {
            if (m.getIdMateria().equalsIgnoreCase(id)) {
                return m;
            }
        }
        return null;
    }

    //  Método Buscar alumno por ID
    public Alumno buscarAlumnoPorID(String id) {
        for (Alumno a : alumnos) {
            if (a.getIdAlumno().equalsIgnoreCase(id)) {
                return a;
            }
        }
        return null;
    }

    // Métodos de acceso para obtener las colecciones
    public List<Alumno> getAlumnos() { 
        return alumnos; 
    }
    
    public List<Profesor> getProfesores() { 
        return profesores; 
    }
    
    public List<Materia> getMaterias() { 
        return materias; 
    }
}