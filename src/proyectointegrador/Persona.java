package proyectointegrador;

import java.util.Scanner;
//import java.util.InputMismatchException;

public class Persona {
    private String nombre;
    private String apellido;
    private int edad;
    private String sexo;

    public Persona(String nombre, String apellido, int edad, String sexo) {
        this.nombre = nombre;
        this.apellido = apellido;
        setEdad(edad);
        setSexo(sexo);
    }

    public String getNombre() { 
        return nombre; 
    }
    
    public String getApellido() { 
        return apellido; 
    }
    
    public int getEdad() { 
        return edad; 
    }
    
    public String getSexo() { 
        return sexo; 
    }
    
    public static void validarSexo(String sexo) {
        sexo = sexo.trim().toUpperCase();

        if (!sexo.equals("H") && !sexo.equals("M")) {
            throw new IllegalArgumentException("Elija H o M para sexo");
        }
    }

    public static void validarEdad(int edad) {
        if (edad <= 0) {
            throw new IllegalArgumentException(
                "Edad inválida, intente nuevamente"
            );
        }
    }
    // Método final para mantener una validación uniforme
    // del sexo en todas las subclases de Persona.
    public final void setSexo(String sexo) {
        validarSexo(sexo);
        this.sexo = sexo.toUpperCase();
    }
    // Método final para evitar su sobrescritura en clases hijas
    // y garantizar la validación de la edad.
    public final void setEdad(int edad) {
        validarEdad(edad);
        this.edad = edad;
    }
    
    public static int leerEdad(Scanner sc) {
        while (true) {
            try {
                int edad = Integer.parseInt(sc.nextLine());
                Persona.validarEdad(edad);
                return edad;
            } catch (NumberFormatException e) {
                System.out.println("Edad inválida, intente nuevamente");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    
    public static String leerSexo(Scanner sc) {
        while (true) {
            try {
                String sexo = sc.nextLine();
                Persona.validarSexo(sexo);
                return sexo.toUpperCase();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}