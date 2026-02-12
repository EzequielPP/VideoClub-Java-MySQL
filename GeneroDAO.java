import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GeneroDAO {
    private String url = "jdbc:mysql://localhost:3306/VideoClub_APEC";
    private String usuario = "root";
    private String clave = "1234"; // Asegúrate de que sea tu clave real

    // 1. Método para INSERTAR datos
    public void insertar(Genero genero) {
        String sql = "INSERT INTO generos (descripcion, estado) VALUES (?, ?)";

        try (Connection con = DriverManager.getConnection(url, usuario, clave);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, genero.getDescripcion());
            ps.setString(2, genero.getEstado());

            ps.executeUpdate();
            System.out.println("¡Género guardado con éxito!");

        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public String[][] obtenerDatosParaTabla() {
        List<String[]> filas = new ArrayList<>();
        String sql = "SELECT * FROM generos";

        try (Connection con = DriverManager.getConnection(url, usuario, clave);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                filas.add(new String[]{
                        String.valueOf(rs.getInt("id")),
                        rs.getString("descripcion"),
                        rs.getString("estado")
                });
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener datos: " + e.getMessage());
            e.printStackTrace();
        }

        // Convertimos la lista dinámica en un arreglo estático para el JTable
        return filas.toArray(new String[0][0]);
    }
}