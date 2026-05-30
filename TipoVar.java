public class TipoVar {
    public static void main(String[] args) {
        System.out.println("*** Uso de var en java ***");
        //Sin el uso de var
        String nombre1 = "Rulas";
        System.out.println("nombre1 = "+ nombre1);
        // Con el uso de var
        var nombre2 = "Jos";
        System.out.println("nombre2 = " + nombre2);
        //Definir otras variables usando var
        var edad = 30;
        System.out.println("edad = " + edad);
        var sueldo = 5000.5F; //se infiere tipo float
        System.out.println(sueldo);
        var esCasado = false;
        esCasado = true;
        System.out.println(esCasado);
        //esCasado = "No"; No podemos asignarun tipo distinto

        //Se debe definir su valor
        //var precio; esto lanza un error, tenemos asignar un valor
        //precio = 10;

        //Sedebe poder inferir el tipo de dato 
        //var apellido = null; no se puede inferir el tipo de dato 

    }
}
