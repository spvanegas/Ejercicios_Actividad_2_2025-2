package Ejercicio_No21;

public class Persona {
    
    String nombre;
    String apellidos;
    String numeroDocumentoIdentidad;
    int anoNacimiento;

    Persona(String nombre, String apellidos, String numeroDocumentoIdentidad, int añoNacimiento) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
        this.anoNacimiento = añoNacimiento;
    }


    void imprimir() {
        System.out.println("Nombre = " + nombre);
        System.out.println("Apellidos = " + apellidos);
        System.out.println("Número de documento de identidad = " + numeroDocumentoIdentidad);
        System.out.println("Año de nacimiento = " + anoNacimiento);
        System.out.println();
    }
}
