public class DetallesInteger {
    public static void main(String[] args) {
        int numero = 42;

        //Convertir a cadena
        String numeroStr = Integer.toString(numero);
        System.out.println("Numero como cadena: " + numeroStr);

        //Valor maximo y minimo 
        System.out.println("Valor maximo de int: " + Integer.MAX_VALUE);
        System.out.println("Valor minimo de int: " + Integer.MIN_VALUE);

        //Parsear cadena a entero
        int parsedNumero = Integer.parseInt("123");
        System.out.println("Numero parseado: " + parsedNumero); 
    }
}
