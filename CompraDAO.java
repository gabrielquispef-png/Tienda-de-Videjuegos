package TiendaVideojuegos;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {

    // Insertar nueva compra
    public void insertarCompra(Compra compra) {
        String sql = "INSERT INTO compra (fecha, id_cliente, total) VALUES (?, ?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, compra.getFecha());
            ps.setInt(2, compra.getIdCliente());
            ps.setDouble(3, compra.getTotal());
            ps.executeUpdate();
            System.out.println("✅ Compra registrada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Listar todas las compras
    public List<Compra> listarCompras() {
        List<Compra> lista = new ArrayList<>();
        String sql = "SELECT * FROM compra";
        try (Connection con = Conexion.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Compra c = new Compra(
                        rs.getInt("id_compra"),
                        rs.getDate("fecha"),
                        rs.getInt("id_cliente"),
                        rs.getDouble("total")
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Actualizar compra
    public void actualizarCompra(Compra compra) {
        String sql = "UPDATE compra SET fecha=?, id_cliente=?, total=? WHERE id_compra=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDate(1, compra.getFecha());
            ps.setInt(2, compra.getIdCliente());
            ps.setDouble(3, compra.getTotal());
            ps.setInt(4, compra.getIdCompra());
            ps.executeUpdate();
            System.out.println("✅ Compra actualizada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Eliminar compra
    public void eliminarCompra(int idCompra) {
        String sql = "DELETE FROM compra WHERE id_compra=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCompra);
            ps.executeUpdate();
            System.out.println("✅ Compra eliminada correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}