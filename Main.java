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
        Scanner scanner = new Scanner(System.in);
        ArrayList<Estudiante> lista = new ArrayList<>();
        int opcion;
        
        do {
            System.out.println("\n--- MENU REGISTRO EC3 ---");
            System.out.println("1. Registrar Estudiante");
            System.out.println("2. Mostrar Estudiantes");
            System.out.println("3. Salir");
            System.out.print("Elija una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el lector
            
            if (opcion == 1) {
                System.out.print("Ingrese nombre: ");
                String nom = scanner.nextLine();
                System.out.print("Ingrese edad: ");
                int ed = scanner.nextInt();
                lista.add(new Estudiante(nom, ed));
                System.out.println("¡Estudiante registrado!");
            } else if (opcion == 2) {
                System.out.println("\n=== LISTA DE ALUMNOS ===");
                if(lista.isEmpty()) System.out.println("No hay alumnos registrados.");
                for (Estudiante e : lista) {
                    System.out.println("- " + e.nombre + " (" + e.edad + " anos)");
                }
            }
        } while (opcion != 3);
        System.out.println("Programa finalizado correctamente.");
    }
}