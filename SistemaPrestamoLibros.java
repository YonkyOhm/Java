import java.util.Scanner;

public class SistemaPrestamoLibros {
    public static void main(String[] args) {
        System.out.println("*** Sistema Prestamo de Libros ***");
        final var DISTANCIA_PERMITIDA_KM = 3;
        @SuppressWarnings("resource")
        var consola = new Scanner(System.in);

        System.out.println("El usuario tiene credencial de estudiante");
        var tieneCredencial = Boolean.parseBoolean(consola.nextLine());

        System.out.println("A cuantos km vives de la biblioteca?");
        var distanciaBibliotecakm = Integer.parseInt(consola.nextLine());

        var esElegiblePrestamo = tieneCredencial || distanciaBibliotecakm <= DISTANCIA_PERMITIDA_KM;
        System.out.println("Eres elegible para un libro? " + esElegiblePrestamo);
    }
}
