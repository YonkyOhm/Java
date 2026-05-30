public class CaracteresEspeciales {
    public static void main(String[] args) {
        //Carecteres Especiales \n
        var cadena1 = "Hola\nMundo";
        System.out.println("cadena1 = " + cadena1);

        //'\t' tabulador
        var cadena2 = "\tHola\tAdios";
        System.out.println("cadena2 = " + cadena2);

        // '\' agregauna comilla simple
        var cadena3 = "Hola \' Mundo";
        System.out.println(cadena3);

        //'\"' agrega comillas dobles
        var cadena4 = "Hola \" Mundo";
        System.out.println(cadena4);

        //'\\' diagonal inversa
        var cadena5 = "Hola \\ Mundo";
        System.out.println(cadena5);
    }
}
