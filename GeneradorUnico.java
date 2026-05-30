import java.util.Random;
import java.util.Scanner;

public class GeneradorUnico {
    public static void main(String[] args) {
        System.out.println("*** Sistema Generador de ID Unico ***");
        try (var consola = new Scanner(System.in)) {
            var aleatorio = new Random();

            //Solicitamos el nombre de usuario 
            System.out.print("Cual es tu nombre: ");
            var nombre = consola.nextLine();
            
            //Solicitamos el apellido
            System.out.print("Cual es tu apellido: ");
            var apellido = consola.nextLine();

            //Solicitamos el nacimiento 
            System.out.print("Cual es tu año de nacimiento: ");
            var anioNacimiento = consola.nextLine();

            //Normalizar los valores 
            var nombre2 = nombre.trim().toUpperCase().substring(0,2);
            var apellido2 = apellido.trim().toUpperCase().substring(0,2);
            var aioNacimiento2 = anioNacimiento.trim().toUpperCase().substring(2);

            //Generar el valor aleatorio
            var numeroAleatorio = aleatorio.nextInt(9999) + 1;

            //Formato de 4 digitos
            var numeroAleatorioFormato = String.format("%04d", numeroAleatorio);

            //Generar el ID Unico
            var idUnico = nombre2 + apellido2 +aioNacimiento2 + numeroAleatorioFormato;

            //Imprimir el ID unico
            System.out.printf("""
                    %nHola %s
                    \tTu nuevo ID generado por el sistema
                    \t%s
                    \tFelicidades
                    """, nombre, idUnico);
        }

    }
}
