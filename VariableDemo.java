public class VariableDemo {
    public static void main(String[] args) {
        //Variables primitivas 
        int edad = 25;
        double salario = 1234.56;
        char inicial = 'R';
        boolean esEmpleado = true;

        //Variables de referencia
        String nombre = "Rulas Perez";
       // int[] numeros = {1,2,3,4,5};

        //Uso de var
        var mensaje = "Bienvenido a java";
        var numero = 100;

        //Imprimri valores
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Salario: " + salario);
        System.out.println("Inicial: " + inicial);
        System.out.println("Es empleado: " + esEmpleado);
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Numero: " + numero);

    }
}
