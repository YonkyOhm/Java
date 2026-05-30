public class DetalleProducto {
    public static void main(String[] args) {
        System.out.println("*** Tienda en Linea (Detalle Producto) ***");
        String nombreProducto = "Telefono";
        int precio = 195;
        double cantidadDisponible = 185.5;
        boolean disponible = true;
        
        //Imprimir el detalle del producto

        System.out.println("Nombre del producto: " + nombreProducto);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad disponible: " + cantidadDisponible);
        System.out.println("Disponibilidad: " + disponible);

        nombreProducto = "Pikachu";
        precio = 200;
        cantidadDisponible = 300.5;
        disponible = false;

        System.out.println();
        System.out.println("Nombre del producto: " + nombreProducto);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad disponible: " + cantidadDisponible);
        System.out.println("Disponibilidad: " + disponible);
    }
}
