public class CLiente {

    private int clienteID;
    private String nombre;
    private String dni;
    private String correo;
    private String telefono;

    public CLiente(int clienteID, String nombre, String dni, String correo, String telefono) {
        setClienteID(clienteID);
        setNombre(nombre);
        setDNI(dni);
        setCorreo(correo);
        setTelefono(telefono);
    }

    public int getClienteID() {
        return clienteID;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDNI() {
        return dni;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setClienteID(int clienteID) {
        if (clienteID <= 0) {
            throw new IllegalArgumentException("El ID del cliente debe ser mayor a 0");
        }
        this.clienteID = clienteID;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public void setDNI(String dni) {
        if (dni == null || dni.trim().isEmpty()) {
            throw new IllegalArgumentException("El DNI no puede estar vacío");
        }
        if (!validarDNI(dni)) {
            throw new IllegalArgumentException("El DNI tiene formato inválido (debe tener 8 dígitos)");
        }
        this.dni = dni;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede estar vacío");
        }
        if (!validarCorreo(correo)) {
            throw new IllegalArgumentException("El formato del correo es inválido");
        }
        this.correo = correo;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío");
        }
        this.telefono = telefono;
    }

    private boolean validarDNI(String dni) {
        return dni.matches("\\d{8}");
    }

    private boolean validarCorreo(String correo) {
        return correo.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }

    public String getInfoContacto() {
        return "Teléfono: " + telefono + ", Correo: " + correo;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "ID=" + clienteID +
                ", nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}