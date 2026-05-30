public class ReservaHotel {
    public static void main(String[] args) {
        System.out.println("*** Sistema de Reserva de Hoteles ***");
        var nombreCliente = "Rulas";
        var diasEstancia = 7;
        var tarifaDiaria = 159.5;
        var vista = true;

        System.out.println("Nombre del cliente = " + nombreCliente);
        System.out.println("Dias de estancia = " + diasEstancia);
        System.out.println("Tarifa diaria = " + tarifaDiaria);
        System.out.println("Habitacion con vista al mar = " + vista);

        nombreCliente = "Poke";
        diasEstancia = 5;
        tarifaDiaria = 160.0;
        vista = false;

        System.out.println("Nombre del cliente = " + nombreCliente);
        System.out.println("Dias de estancia = " + diasEstancia);
        System.out.println("Tarifa diaria = " + tarifaDiaria);
        System.out.println("Habitacion con vista al mar = " + vista);

    }
}
