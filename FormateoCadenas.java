public class FormateoCadenas {
    public static void main(String[] args) {
        System.out.println("*** Formateo de Cadenas ***");
        var nombre = "Elias";
        var edad = 58;
        var salario = 21000.52;

        //String.format
        var mensaje = String.format("Nombre: %s, Edad: %d, Salario: $%.2f", nombre, edad, salario);
        System.out.println(mensaje);

        //metodo printf
        System.out.printf("Nombre: %s, Edad: %d, Salario: $%.2f%n", nombre, edad, salario);

        var numeroEmpleado = 12;

        //Formateo con text block
        mensaje = """
                %n Detalle de la persona:\s
                ------------------------
                \tNombre: %s
                \tNo. Empleado: %04d
                \tEdad: %d anos
                \tSalario $%.2f
                """.formatted(nombre, numeroEmpleado, edad, salario);
        System.out.println(mensaje);
        
        //Formateo con text block y prinf directamente 
        System.out.printf("""
                %nDetalle Persona
                ----------------
                \tNombre: %s
                \tNo. Empleado: %04d
                \tEdad: %d anos
                \tSalario: $%.2f
                """, nombre, numeroEmpleado, edad, salario);
    }
}
