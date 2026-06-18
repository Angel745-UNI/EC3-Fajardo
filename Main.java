import java.util.Scanner;
import java.util.ArrayList;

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
        // Ahora el sistema tiene una lista para guardar datos
        ArrayList<Estudiante> lista = new ArrayList<>();
        
        System.out.println("1. Registrar Estudiante");
        System.out.println("2. Mostrar Estudiantes");
        System.out.println("3. Salir");
    }
}