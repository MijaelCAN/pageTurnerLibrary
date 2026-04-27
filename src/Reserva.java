import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reserva {

    public static final String ESTADO_ACTIVA = "Activa";
    public static final String ESTADO_COMPLETADA = "Completada";
    public static final String ESTADO_CANCELADA = "Cancelada";

    private int reservaID;
    private int clienteID;
    private int libroID;
    private LocalDateTime fecha;
    private String estado;
    private LocalDateTime fechaCompletada;

    public Reserva(int reservaID, int clienteID, int libroID, LocalDateTime fecha) {
        setReservaID(reservaID);
        setClienteID(clienteID);
        setLibroID(libroID);
        setFecha(fecha);
        this.estado = ESTADO_ACTIVA;
        this.fechaCompletada = null;
    }

    public int getReservaID() {
        return reservaID;
    }

    public int getClienteID() {
        return clienteID;
    }

    public int getLibroID() {
        return libroID;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public String getEstado() {
        return estado;
    }

    public LocalDateTime getFechaCompletada() {
        return fechaCompletada;
    }

    public void setReservaID(int reservaID) {
        if (reservaID <= 0) {
            throw new IllegalArgumentException("El ID de reserva debe ser mayor a 0");
        }
        this.reservaID = reservaID;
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

    public void setFecha(LocalDateTime fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula");
        }
        this.fecha = fecha;
    }

    public boolean completarReserva() {
        if (estado.equals(ESTADO_ACTIVA)) {
            estado = ESTADO_COMPLETADA;
            fechaCompletada = LocalDateTime.now();
            return true;
        }
        return false;
    }

    public boolean cancelarReserva() {
        if (!estado.equals(ESTADO_COMPLETADA)) {
            estado = ESTADO_CANCELADA;
            fechaCompletada = LocalDateTime.now();
            return true;
        }
        return false;
    }
    public boolean estaActiva() {
        return estado.equals(ESTADO_ACTIVA);
    }

    public String getFechaFormato() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fecha.format(formatter);
    }

    public String getFechaCompletadaFormato() {
        if (fechaCompletada == null) {
            return "N/A";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fechaCompletada.format(formatter);
    }

    public String generarReporte() {
        return "===== REPORTE DE RESERVA =====\n" +
                "ID Reserva: " + reservaID + "\n" +
                "Cliente ID: " + clienteID + "\n" +
                "Libro ID: " + libroID + "\n" +
                "Fecha Solicitud: " + getFechaFormato() + "\n" +
                "Estado: " + estado + "\n" +
                "Fecha Completada: " + getFechaCompletadaFormato() + "\n" +
                "================================";
    }
    @Override
    public String toString() {
        return "Reserva{" +
                "ID=" + reservaID +
                ", clienteID=" + clienteID +
                ", libroID=" + libroID +
                ", fecha=" + getFechaFormato() +
                ", estado='" + estado + '\'' +
                '}';
    }
}