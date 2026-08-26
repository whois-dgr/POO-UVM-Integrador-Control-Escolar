package proyectointegrador;

import java.util.List; // SE AGREGA import de List

/**
 *
 * @author dgr
 * @author lagm
 */

public class Alumno extends Persona { // SE AGREGA herencia de Persona
    
    //ATRIBUTOS
    private static int contador = 0; //se agrega contador para generar IDs de Alumno
    private String idAlumno;
    // Se removieron nombre, apellido, edad y sexo porque se heredan de Persona
    private String noControlEscolar;
    private int semestre;
    private List<Materia> materias; // SE CAMBIA Materia[] por List<Materia>
    
    //Constructor
    public Alumno(String nombre, String apellido, String noControlEscolar,
                  int edad, String sexo, int semestre, List<Materia> materias) {
        super(nombre, apellido, edad, sexo); // Llama al constructor de Persona
        this.idAlumno = "A" + (++contador);//Genera un ID único para el alumno usando autoincremento en el contador
        this.noControlEscolar = noControlEscolar;
        this.semestre = semestre;
        this.materias = materias;
    }
    
    public String getIdAlumno() { 
        return idAlumno; 
    } //Retorna el ID único del Alumno

    public String getNoControlEscolar() { 
        return noControlEscolar; 
    } //Regresa el número de control escolar

    public int getSemestre() { 
        return semestre; 
    } //Regresa el semestre

    public List<Materia> getMaterias() { 
        return materias; 
    } //Accede a la lista materias y retorna las materias asignadas al alumno
}