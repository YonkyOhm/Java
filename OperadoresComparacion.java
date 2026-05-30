public class OperadoresComparacion {
    public static void main(String[] args) {
        System.out.println("*** Operadores relacionales ***");
        int a=3, b=2;
        //Igualdad ==
        var resultado = a==b;
        System.out.println("es igual = " + resultado);
        //Distinto !=
        resultado = a!=b;
        System.out.println("distinto que = " + resultado);
        //Mayor que 
        resultado = a>b;
        System.out.println("mayor que = " + resultado);
        //Menor que
        resultado = a<b;
        System.out.println("menor que = " + resultado);
        //Mayor o igual que
        resultado = a>=b;
        System.out.println("mayor o igual que = " + resultado);
        //Menor o igual que 
        resultado = a<=b;
        System.out.println("menor o igual que  = " + resultado);
    }
}