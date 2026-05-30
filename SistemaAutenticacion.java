import java.util.Scanner;

public class SistemaAutenticacion {
    public static void main(String[] args) {
        System.out.println("*** Sistema de Autenticacion ***");
        final var USUARIO_VALIDO = "yonky";
        final var PASSWORD_VALIDO = "123";

        @SuppressWarnings("resource")
        var consola = new Scanner(System.in);

        System.out.println("Cual es tu usuario? ");
        var usuarioIngresado = consola.nextLine();

        System.out.println("Cual es tu password");
        var passwordIngresado = consola.nextLine();

        var sonDatosCorrectos = usuarioIngresado.equals(USUARIO_VALIDO) && passwordIngresado.equals(PASSWORD_VALIDO);

        System.out.println("son correctos los datos? " + sonDatosCorrectos);
    }
}
