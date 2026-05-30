import java.util.Random;

public class NumerosAleattorios {
    public static void main(String[] args) {
        System.out.println("*** Numeros Aleatorios ***");
        var numeroRan = new Random();

        //Generar un numero aleatorio entre 0 y 9
        var numeroAleatorio = numeroRan.nextInt(10);
        System.out.println("numeroAleatorio = " + numeroAleatorio);

        //Generar un numero aleatorio entre 1 y 10
        numeroAleatorio = numeroRan.nextInt(10) + 1;
        System.out.println("numeroAleatorio entre 1 y 10 = " + numeroAleatorio);

        //Generar un numero flotante entre 0.0 y  1.0
        var flotatnteAleatorio = numeroRan.nextFloat();
        System.out.println("flotanteAleatorio = " + flotatnteAleatorio);

        //Simular el lanzamiento de un dado (1 y 6)
        var dado = numeroRan.nextInt(6) +1;
        System.out.println("Resultado dado = " + dado);

    }
}
