package TiendaVideojuegos;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleCompraDAO {

    // Insertar detalle de compra
    public void insertarDetalle(DetalleCompra detalle) {
        String sql = "INSERT INTO detalle_compra (id_compra, id_videojuego, cantidad, subtotal) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, detalle.getIdCompra());
            ps.setInt(2, detalle.getIdVideojuego());
            ps.setInt(3, detalle.getCantidad());
            ps.setDouble(4, detalle.getSubtotal());
            ps.executeUpdate();
            System.out.println("✅ Detalle de compra insertado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Listar detalles de una compra específica
    public List<DetalleCompra> listarDetallesPorCompra(int idCompra) {
        List<DetalleCompra> lista = new ArrayList<>();
        String sql = "SELECT * FROM detalle_compra WHERE id_compra=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCompra);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DetalleCompra d = new DetalleCompra(
                        rs.getInt("id_detalle"),
                        rs.getInt("id_compra"),
                        rs.getInt("id_videojuego"),
                        rs.getInt("cantidad"),
                        rs.getDouble("subtotal")
                );
                lista.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Actualizar detalle de compra
    public void actualizarDetalle(DetalleCompra detalle) {
        String sql = "UPDATE detalle_compra SET id_compra=?, id_videojuego=?, cantidad=?, subtotal=? WHERE id_detalle=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, detalle.getIdCompra());
            ps.setInt(2, detalle.getIdVideojuego());
            ps.setInt(3, detalle.getCantidad());
            ps.setDouble(4, detalle.getSubtotal());
            ps.setInt(5, detalle.getIdDetalle());
            ps.executeUpdate();
            System.out.println("✅ Detalle de compra actualizado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Eliminar detalle de compra
    public void eliminarDetalle(int idDetalle) {
        String sql = "DELETE FROM detalle_compra WHERE id_detalle=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idDetalle);
            ps.executeUpdate();
            System.out.println("✅ Detalle de compra eliminado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}