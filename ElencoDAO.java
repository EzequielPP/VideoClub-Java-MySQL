import java.sql.*;

public class ElencoDAO {
    private String url = "jdbc:mysql://localhost:3306/VideoClub_APEC";
    private String usuario = "root";
    private String clave = "1234";

    public void insertar(Elenco el) {
        String sql = "INSERT INTO elenco (nombre, estado) VALUES (?, ?)";

        try (Connection con = DriverManager.getConnection(url, usuario, clave);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, el.getNombre());
            ps.setString(2, el.getEstado());

            ps.executeUpdate();
            System.out.println("Miembro del elenco '" + el.getNombre() + "' guardado.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String[][] obtenerDatosParaTabla() {
        java.util.List<String[]> filas = new java.util.ArrayList<>();
        String sql = "SELECT * FROM elenco";
        try (Connection con = DriverManager.getConnection(url, usuario, clave);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                filas.add(new String[]{
                        String.valueOf(rs.getInt("id")),
                        rs.getString("nombre"),
                        rs.getString("estado")
                });
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return filas.toArray(new String[0][0]);
    }
}