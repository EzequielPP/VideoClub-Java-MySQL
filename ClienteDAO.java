import java.sql.*;

public class ClienteDAO {
    private String url = "jdbc:mysql://localhost:3306/VideoClub_APEC";
    private String usuario = "root";
    private String clave = "1234";

    public void insertar(Cliente cliente) {
        String sql = "INSERT INTO clientes (nombre, cedula, no_tarjeta_cr, limite_credito, tipo_persona, estado) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, usuario, clave);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getCedula());
            ps.setString(3, cliente.getTarjetaCR());
            ps.setDouble(4, cliente.getLimiteCredito());
            ps.setString(5, cliente.getTipoPersona());
            ps.setString(6, cliente.getEstado());

            ps.executeUpdate();
            System.out.println("Cliente " + cliente.getNombre() + " guardado con éxito.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public String[][] obtenerDatosParaTabla() {
        java.util.List<String[]> filas = new java.util.ArrayList<>();
        String sql = "SELECT * FROM clientes";
        try (Connection con = DriverManager.getConnection(url, usuario, clave);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                filas.add(new String[]{
                        String.valueOf(rs.getInt("id")),
                        rs.getString("nombre"),
                        rs.getString("cedula"),
                        String.valueOf(rs.getDouble("limite_credito")),
                        rs.getString("tipo_persona")
                });
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return filas.toArray(new String[0][0]);
    }
}