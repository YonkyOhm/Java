import java.util.Scanner;

public class ManejoConsola {
    public static void main(String[] args) {
        try (//Introducir valores por consola 
        var consola = new Scanner(System.in)) {
            System.out.println("Escribe tu nombre: ");
            var nombre = consola.nextLine();
            System.out.println("nombre = " + nombre);
        }


    }
}
