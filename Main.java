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
        
        System.out.println("=== REGISTRANDO ESTUDIANTE ===");
        System.out.print("Ingrese nombre: ");
        String nom = scanner.nextLine();
        System.out.print("Ingrese edad: ");
        int ed = scanner.nextInt();
        
        // Guardamos en la lista que creamos en el paso anterior
        lista.add(new Estudiante(nom, ed));
        System.out.println("Estudiante registrado con exito.");
    }
}