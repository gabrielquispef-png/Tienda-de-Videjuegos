package TiendaVideojuegos;

import java.sql.Date;

public class Compra {
    private int idCompra;
    private Date fecha;
    private int idCliente;
    private double total;

    // Constructor vacío
    public Compra() {}

    // Constructor completo
    public Compra(int idCompra, Date fecha, int idCliente, double total) {
        this.idCompra = idCompra;
        this.fecha = fecha;
        this.idCliente = idCliente;
        this.total = total;
    }

    // Getters y Setters
    public int getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Compra{" +
                "idCompra=" + idCompra +
                ", fecha=" + fecha +
                ", idCliente=" + idCliente +
                ", total=" + total +
                '}';
    }
}