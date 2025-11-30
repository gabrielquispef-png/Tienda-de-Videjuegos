package TiendaVideojuegos;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VideojuegoDAO {

    // Insertar videojuego
    public void insertarVideojuego(Videojuego v) {
        String sql = "INSERT INTO videojuego (titulo, genero, precio, plataforma) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, v.getTitulo());
            ps.setString(2, v.getGenero());
            ps.setDouble(3, v.getPrecio());
            ps.setString(4, v.getPlataforma());
            ps.executeUpdate();
            System.out.println("✅ Videojuego insertado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Listar videojuegos
    public List<Videojuego> listarVideojuegos() {
        List<Videojuego> lista = new ArrayList<>();
        String sql = "SELECT * FROM videojuego";
        try (Connection con = Conexion.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Videojuego v = new Videojuego(
                        rs.getInt("id_videojuego"),
                        rs.getString("titulo"),
                        rs.getString("genero"),
                        rs.getDouble("precio"),
                        rs.getString("plataforma")
                );
                lista.add(v);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Actualizar videojuego
    public void actualizarVideojuego(Videojuego v) {
        String sql = "UPDATE videojuego SET titulo=?, genero=?, precio=?, plataforma=? WHERE id_videojuego=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, v.getTitulo());
            ps.setString(2, v.getGenero());
            ps.setDouble(3, v.getPrecio());
            ps.setString(4, v.getPlataforma());
            ps.setInt(5, v.getIdVideojuego());
            ps.executeUpdate();
            System.out.println("✅ Videojuego actualizado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Eliminar videojuego
    public void eliminarVideojuego(int idVideojuego) {
        String sql = "DELETE FROM videojuego WHERE id_videojuego=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idVideojuego);
            ps.executeUpdate();
            System.out.println("✅ Videojuego eliminado correctamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}