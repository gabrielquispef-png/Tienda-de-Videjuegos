package TiendaVideojuegos;
public class DetalleCompra {
    private int idDetalle;
    private int idCompra;
    private int idVideojuego;
    private int cantidad;
    private double subtotal;

    // Constructor vacío
    public DetalleCompra() {}

    // Constructor completo
    public DetalleCompra(int idDetalle, int idCompra, int idVideojuego, int cantidad, double subtotal) {
        this.idDetalle = idDetalle;
        this.idCompra = idCompra;
        this.idVideojuego = idVideojuego;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }

    // Getters y Setters
    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
    }

    public int getIdVideojuego() {
        return idVideojuego;
    }

    public void setIdVideojuego(int idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    @Override
    public String toString() {
        return "DetalleCompra{" +
                "idDetalle=" + idDetalle +
                ", idCompra=" + idCompra +
                ", idVideojuego=" + idVideojuego +
                ", cantidad=" + cantidad +
                ", subtotal=" + subtotal +
                '}';
    }
}