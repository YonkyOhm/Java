public class ComparacionCadenas {
    public static void main(String[] args) {
        //Comparacion d ecadenas (pool de cadenas)
        var cadena1 = "Java";
        var cadena2 = "Java";
        var cadena3 = new String("Java");
        //comparcion d ecadenas (==) comparan la referencia en memoria
        System.out.println("cadena1 es igual en referencia a cadena2");
        System.out.println(cadena1 == cadena2);
        //comparamos cadena1 con cadena3 (referencia)
        System.out.println("cadena1 es igual en referencia a cadena3");
        System.out.println(cadena1 == cadena3);

        //Comaparar contenido usaremos metodo equals
        System.out.println("cadena1 es igualen contenidoa cadena3");
        System.out.println(cadena1.equals(cadena3));
    }
}
