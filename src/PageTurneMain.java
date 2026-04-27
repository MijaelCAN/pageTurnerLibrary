import java.time.LocalDateTime;

public class PageTurneMain {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  SISTEMA LIBRERÍA PAGETURNER");
        System.out.println("========================================\n");


        System.out.println("1. REGISTRANDO LIBROS EN EL SISTEMA");
        System.out.println("-----------------------------------------");

        Libro libro1 = new Libro(1, "Estructuras de Datos en Java",
                "Goodrich & Tamassia", "978-0-13-468599-1",
                89.99, 5);

        Libro libro2 = new Libro(2, "Programación Orientada a Objetos",
                "Grady Booch", "978-0-13-468599-2",
                75.50, 0);

        Libro libro3 = new Libro(3, "UML de manera sencilla",
                "Kendall Scott", "978-0-13-468599-3",
                65.00, 10);

        System.out.println(libro1);
        System.out.println(libro2);
        System.out.println(libro3);
        System.out.println();


        System.out.println("2. REGISTRANDO CLIENTES");
        System.out.println("-----------------------------------------");

        CLiente cliente1 = new CLiente(1, "Juan Pérez", "12345678",
                "juan.perez@email.com", "987654321");

        CLiente cliente2 = new CLiente(2, "María García", "87654321",
                "maria.garcia@email.com", "912345678");

        System.out.println(cliente1);
        System.out.println(cliente2);
        System.out.println();


        System.out.println("3. PROCESANDO VENTAS");
        System.out.println("-----------------------------------------");


        Venta venta1 = new Venta(1, cliente1.getClienteID(), libro1.getLibroID(),
                2, libro1.getPrecio(), LocalDateTime.now());

        if (libro1.reducirStock(venta1.getCantidad())) {
            System.out.println("✓ Venta registrada exitosamente");
            System.out.println(venta1);
            System.out.println("\nDetalles de la compra:");
            System.out.println(venta1.generarComprobante());
        } else {
            System.out.println("✗ Error: No hay stock suficiente");
        }
        System.out.println();


        Venta venta2 = new Venta(2, cliente2.getClienteID(), libro1.getLibroID(),
                3, libro1.getPrecio(), LocalDateTime.now());

        if (libro1.reducirStock(venta2.getCantidad())) {
            System.out.println("✓ Venta registrada exitosamente");
            System.out.println(venta2);
        } else {
            System.out.println("✗ Error: No hay stock suficiente");
        }
        System.out.println();


        System.out.println("4. DISPONIBILIDAD DE LIBROS");
        System.out.println("-----------------------------------------");
        System.out.println("Libro 1 disponible: " + libro1.estaDisponible() +
                " (Stock: " + libro1.getStock() + ")");
        System.out.println("Libro 2 disponible: " + libro2.estaDisponible() +
                " (Stock: " + libro2.getStock() + ")");
        System.out.println("Libro 3 disponible: " + libro3.estaDisponible() +
                " (Stock: " + libro3.getStock() + ")");
        System.out.println();


        System.out.println("5. PROCESANDO RESERVAS");
        System.out.println("-----------------------------------------");


        Reserva reserva1 = new Reserva(1, cliente1.getClienteID(),
                libro1.getLibroID(), LocalDateTime.now());

        System.out.println("✓ Reserva creada:");
        System.out.println(reserva1);
        System.out.println("\nEstado de la reserva: " + reserva1.getEstado());
        System.out.println();


        Reserva reserva2 = new Reserva(2, cliente2.getClienteID(),
                libro2.getLibroID(), LocalDateTime.now());

        System.out.println("✓ Reserva creada:");
        System.out.println(reserva2);
        System.out.println();


        System.out.println("6. COMPLETANDO UNA RESERVA");
        System.out.println("-----------------------------------------");


        libro1.aumentarStock(5);
        System.out.println("✓ Se repuso stock del libro 1 (nuevo stock: " +
                libro1.getStock() + ")");


        if (reserva1.completarReserva()) {
            System.out.println("✓ Reserva completada");
            System.out.println(reserva1.generarReporte());
        }
        System.out.println();

        // ===== INFORMACIÓN DE CONTACTO =====
        System.out.println("7. INFORMACIÓN DE CONTACTO DE CLIENTES");
        System.out.println("-----------------------------------------");
        System.out.println(cliente1.getNombre() + ": " + cliente1.getInfoContacto());
        System.out.println(cliente2.getNombre() + ": " + cliente2.getInfoContacto());
        System.out.println();

        // ===== REPORTE FINAL =====
        System.out.println("8. RESUMEN FINAL");
        System.out.println("-----------------------------------------");
        System.out.println("Total de ventas realizadas: 2");
        System.out.println("Ingresos totales: S/ " +
                String.format("%.2f", (venta1.getTotalVenta() + venta2.getTotalVenta())));
        System.out.println("Stock total de libros: " +
                (libro1.getStock() + libro2.getStock() + libro3.getStock()));
        System.out.println("\n========================================");
        System.out.println("SISTEMA FINALIZADO");
        System.out.println("========================================");
    }
}