package proyectointegrador;

/**
 *
 * @author dgr
 * @author lagm
 */
public class Profesor extends Persona { // SE AGREGA herencia de Persona
    
    //ATRIBUTOS
    private static int contador = 0; //se agrega contador para generar IDs de profesor
    private String idProfesor;
    // Se removieron nombre, apellido, sexo y edad porque se heredan de Persona
    private String titulo;
    private String cedulaProfesional;
    
    //Constructor
    public Profesor(String nombre, String apellido, int edad, String sexo,
                     String titulo, String cedulaProfesional) {
        super(nombre, apellido, edad, sexo); // Llama al constructor de la clase base Persona
        this.idProfesor = "P" + (++contador); //Genera un ID único para el profesor usando autoincremento en el contador
        this.titulo = titulo;
        this.cedulaProfesional = cedulaProfesional;
    }
    
    //METODOS
    
    //SE AGREGA MÉTODO PARA OBTENER ID DEL PROFESOR
    public String getIdProfesor() { 
        return idProfesor; 
    } //Regresa el ID único del profesor
    
    public String getTitulo() { 
        return titulo; 
    } //Regresa el título

    public String getCedulaProfesional() { 
        return cedulaProfesional; 
    } //Regresa la Cedula
}
