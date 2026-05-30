import java.util.Scanner;

public class CalculoAreaRectangulo {
    public static void main(String[] args) {
        System.out.println("*** Calculo del  Area de un Rectangulo ***");

        @SuppressWarnings("resource")
        var consola = new Scanner(System.in);

        System.out.println("Proporciona la base: ");
        var base = Integer.parseInt(consola.nextLine());

        System.out.println("Proporciona la altura");
        var altura = Integer.parseInt(consola.nextLine());

        //Realizacion del calculo del area
        var areaRactangulo = base*altura;
        System.out.println("Area del rectangulo: " + areaRactangulo);

        //Realizacion del calculo de perimetro
        var perimetroRectangulo = (base + altura) *2;
        System.out.println("Perimetro del rectangulo: " + perimetroRectangulo);
    }
}
