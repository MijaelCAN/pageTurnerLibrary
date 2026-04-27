/**
 * En caso de Realizarlo en una web o como servicio de API con SpringBoot, podriamos utilizar la libreria LOMBOK
 * Nos ahorrariamos en codigo, solo declarando las variables
 */
public class Libro {

    private int libroID;
    private String titulo;
    private String autor;
    private String isbn;
    private double precio;
    private int stock;

    public Libro(int libroID, String titulo, String autor, String isbn, double precio, int stock) {
        setLibroID(libroID);
        setTitulo(titulo);
        setAutor(autor);
        setISBN(isbn);
        setPrecio(precio);
        setStock(stock);
    }

    public int getLibroID() {
        return libroID;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setLibroID(int libroID) {
        if (libroID <= 0) {
            throw new IllegalArgumentException("El ID del libro debe ser mayor a 0");
        }
        this.libroID = libroID;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("El autor no puede estar vacío");
        }
        this.autor = autor;
    }

    public void setISBN(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("El ISBN no puede estar vacío");
        }
        this.isbn = isbn;
    }

    public void setPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.precio = precio;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        this.stock = stock;
    }

    public boolean reducirStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }

        if (stock >= cantidad) {
            stock -= cantidad;
            return true;
        }

        return false;
    }

    public void aumentarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        stock += cantidad;
    }
    public boolean estaDisponible() {
        return stock > 0;
    }


    @Override
    public String toString() {
        return "Libro{" +
                "ID=" + libroID +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }
}