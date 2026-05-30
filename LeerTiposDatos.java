import java.util.Scanner;

public class LeerTiposDatos {
    public static void main(String[] args) {
        try (//leer disintos tipos de datos
                // Leer un tipo int
        var consola = new Scanner(System.in)) {
            System.out.println("Ingresa tu edad: ");
            var edad = consola.nextInt();
            System.out.println("edad = " + edad);

            //leer un tipo double
            System.out.println("Ingresa tu altura: ");
            var altura = consola.nextDouble();
            System.out.println("altura = " + altura);

            //consimimos el caracter de salto de linea 
            consola.nextLine();
            //leer un tipo String
            System.out.println("Ingresa tu nombre: ");
            var nombre = consola.nextLine();
            System.out.println("nombre = " + nombre);

            //Conversion de datos 
            System.out.println("Proporciona un valor entero: ");
            //var enteroString = consola.nextLine();
            //var entero = Integer.parseInt(enteroString);
            var entero = Integer.parseInt(consola.nextLine());
            System.out.println("entero = " + entero);

            //tipo Flotante
            System.out.println("Proporciona un valor flotante: ");
            var flotante = Float.parseFloat(consola.nextLine());
            System.out.println("flotante = " + flotante);
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        
        //Double.parseDouble()
        //Boolean.parseBoolean()
    }
}

