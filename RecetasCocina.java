import java.util.Scanner;

public class RecetasCocina {
    public static void main(String[] args) {
        System.out.println("*** Recetas de Cocina ***");
        try (var consola = new Scanner(System.in)) {
            //Nombre de la receta
            System.out.println("Nombre de la receta: ");
            var nombreReceta = consola.nextLine();

            //Ingredientes principales
            System.out.println("Ingredientes principales: ");
            var ingredientes = consola.nextLine();

            //Tiempo de preparacion 
            System.out.println("Tiempo de preparacion: ");
            var tiempoPreparacion = Integer.parseInt(consola.nextLine());

            //Dificultad
            System.out.println("Dificultad: ");
            var dificultad = consola.nextLine();

            //Impresion de la receta
            System.out.println("\nReceta de Cocina");
            System.out.println("\tNombre de la receta: " + nombreReceta);
            System.out.println("\tIngredientes principales: " + ingredientes);
            System.out.println("\tTiempo de preparacion: " + tiempoPreparacion);
            System.out.println("\tDificultad: " + dificultad);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

    }
}
