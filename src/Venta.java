import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Venta {

    private int ventaID;
    private int clienteID;
    private int libroID;
    private int cantidad;
    private LocalDateTime fecha;
    private double precioUnitario;
    private double totalVenta;

    public Venta(int ventaID, int clienteID, int libroID, int cantidad,
                 double precioUnitario, LocalDateTime fecha) {
        setVentaID(ventaID);
        setClienteID(clienteID);
        setLibroID(libroID);
        setCantidad(cantidad);
        setPrecioUnitario(precioUnitario);
        setFecha(fecha);
        calcularTotal();
    }

    public int getVentaID() {
        return ventaID;
    }

    public int getClienteID() {
        return clienteID;
    }

    public int getLibroID() {
        return libroID;
    }

    public int getCantidad() {
        return cantidad;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double getTotalVenta() {
        return totalVenta;
    }

    public void setVentaID(int ventaID) {
        if (ventaID <= 0) {
            throw new IllegalArgumentException("El ID de venta debe ser mayor a 0");
        }
        this.ventaID = ventaID;
    }

    public void setClienteID(int clienteID) {
        if (clienteID <= 0) {
            throw new IllegalArgumentException("El ID del cliente debe ser mayor a 0");
        }
        this.clienteID = clienteID;
    }

    public void setLibroID(int libroID) {
        if (libroID <= 0) {
            throw new IllegalArgumentException("El ID del libro debe ser mayor a 0");
        }
        this.libroID = libroID;
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        this.cantidad = cantidad;
        calcularTotal();
    }

    public void setPrecioUnitario(double precioUnitario) {
        if (precioUnitario < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.precioUnitario = precioUnitario;
        calcularTotal();
    }

    public void setFecha(LocalDateTime fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula");
        }
        this.fecha = fecha;
    }

    public void calcularTotal() {
        this.totalVenta = Math.round(cantidad * precioUnitario * 100.0) / 100.0;
    }
    public String getFechaFormato() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fecha.format(formatter);
    }

    public String generarComprobante() {
        return "===== COMPROBANTE DE VENTA =====\n" +
                "ID Venta: " + ventaID + "\n" +
                "Fecha: " + getFechaFormato() + "\n" +
                "Cliente ID: " + clienteID + "\n" +
                "Libro ID: " + libroID + "\n" +
                "Cantidad: " + cantidad + "\n" +
                "Precio Unitario: S/ " + String.format("%.2f", precioUnitario) + "\n" +
                "TOTAL: S/ " + String.format("%.2f", totalVenta) + "\n" +
                "================================";
    }
    @Override
    public String toString() {
        return "Venta{" +
                "ID=" + ventaID +
                ", clienteID=" + clienteID +
                ", libroID=" + libroID +
                ", cantidad=" + cantidad +
                ", fecha=" + getFechaFormato() +
                ", precioUnitario=" + precioUnitario +
                ", totalVenta=" + totalVenta +
                '}';
    }
}