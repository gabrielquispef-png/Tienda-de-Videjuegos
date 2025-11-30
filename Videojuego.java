package TiendaVideojuegos;
public class Videojuego {
    private int idVideojuego;
    private String titulo;
    private String genero;
    private double precio;
    private String plataforma;

    // Constructor vacío
    public Videojuego() {}

    // Constructor completo
    public Videojuego(int idVideojuego, String titulo, String genero, double precio, String plataforma) {
        this.idVideojuego = idVideojuego;
        this.titulo = titulo;
        this.genero = genero;
        this.precio = precio;
        this.plataforma = plataforma;
    }

    // Getters y Setters
    public int getIdVideojuego() {
        return idVideojuego;
    }

    public void setIdVideojuego(int idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    @Override
    public String toString() {
        return "Videojuego{" +
                "idVideojuego=" + idVideojuego +
                ", titulo='" + titulo + '\'' +
                ", genero='" + genero + '\'' +
                ", precio=" + precio +
                ", plataforma='" + plataforma + '\'' +
                '}';
    }
}