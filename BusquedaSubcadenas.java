public class BusquedaSubcadenas {
    public static void main(String[] args) {
        //Buscar subcadenas
        //indexof - Devuelve el indice de la primera aparicion de la subcadena
        var cadena1 = "Hola mundo";
        //Subcadena a buscar "Hola"
        var indice1 = cadena1.indexOf("Hola");
        System.out.println("indice1 = " + indice1);
        //lastIndexof - ultima aparicion de la subcadena 
        var indice2 = cadena1.lastIndexOf("mundo");
        System.out.println(indice2);
        var indice3 = cadena1.indexOf("java");
        System.out.println(indice3);
    }
}
