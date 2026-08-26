/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectointegrador;

/**
 *
 * @author dgr
 * @author lagm
 */
//Clase Materia

public class Materia {
    
    //ATRIBUTOS
    private static int contador = 0; //se agrega contador para generar de IDs de materia
    private String idMateria;
    private String nombre;
    private int numeroCreditos;
    private Profesor profesor;
    
    //Constructor
    public Materia(String nombre, int numeroCreditos, Profesor profesor) {
        this.idMateria = "M" + (++contador); //Genera un ID único para la materia usando autoincremento en el contador
        this.nombre = nombre;
        this.numeroCreditos = numeroCreditos;
        this.profesor = profesor;
    }
    
    //MÉTODOS
    public String getIdMateria() { 
        return idMateria; 
    } //Regresa el ID de la materia
    
    public String getNombre() { 
        return nombre; 
    } //Regresa el nombre de la materia

    public int getNumeroCreditos() { 
        return numeroCreditos; 
    } //Regresa el número de créditos

    public Profesor getProfesor() { 
        return profesor; 
    } //Regresa el profesor titular
}
