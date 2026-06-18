import java.util.Scanner;

class Estudiante {
    String nombre;
    int edad;
    Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE REGISTRO DE ESTUDIANTES ===");
        System.out.println("1. Registrar Estudiante");
        System.out.println("2. Mostrar Estudiantes");
        System.out.println("3. Salir");
    }
}