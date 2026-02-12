import java.sql.*;

public class ArticuloDAO {
    private String url = "jdbc:mysql://localhost:3306/VideoClub_APEC";
    private String usuario = "root";
    private String clave = "1234"; // Tu clave real

    public void insertar(Articulo art) {
        String sql = "INSERT INTO articulos (titulo, id_genero, tipo_articulo, idioma, costo_renta, dias_renta, estado) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, usuario, clave);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, art.getTitulo());
            ps.setInt(2, art.getIdGenero());
            ps.setString(3, art.getTipoArticulo());
            ps.setString(4, art.getIdioma());
            ps.setDouble(5, art.getCostoRenta());
            ps.setInt(6, art.getDiasRenta());
            ps.setString(7, art.getEstado());

            ps.executeUpdate();
            System.out.println("Artículo '" + art.getTitulo() + "' registrado en el inventario.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String[][] obtenerDatosParaTabla() {
        java.util.List<String[]> filas = new java.util.ArrayList<>();
        String sql = "SELECT * FROM articulos";
        try (Connection con = DriverManager.getConnection(url, usuario, clave);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                filas.add(new String[]{
                        String.valueOf(rs.getInt("id")),
                        rs.getString("titulo"),
                        String.valueOf(rs.getInt("id_genero")),
                        rs.getString("tipo_articulo"),
                        String.valueOf(rs.getDouble("costo_renta"))
                });
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return filas.toArray(new String[0][0]);
    }
}