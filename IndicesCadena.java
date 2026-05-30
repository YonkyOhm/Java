public class IndicesCadena {

    public static void main(String[] args) {
      //Manejo deindices en una cadena 
      var cadena1 = "Hola mundo";
      System.out.println(cadena1);

      //Recuperrar el primer caraacter
      var primerCaracter = cadena1.charAt(0);//charAt recupera el caracter 'H'
      System.out.println(primerCaracter);
      //recuperar el ultimo caracter
      var ultimoCaracter = cadena1.charAt(9);
      System.out.println(ultimoCaracter);
      var medioCaracter = cadena1.charAt(5);
      System.out.println(medioCaracter);
    }
}