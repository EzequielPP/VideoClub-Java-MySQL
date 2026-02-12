import java.sql.*;

public class EmpleadoDAO {
    private String url = "jdbc:mysql://localhost:3306/VideoClub_APEC";
    private String usuario = "root";
    private String clave = "1234";

    public void insertar(Empleado emp) {
        // Usamos los campos que tienes en tu tabla: nombre, cedula, tanda_labor, porciento_comision, estado
        String sql = "INSERT INTO empleados (nombre, cedula, tanda_labor, porciento_comision, estado) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, usuario, clave);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getCedula());
            ps.setString(3, emp.getTandaLabor());
            ps.setDouble(4, emp.getPorcientoComision());
            ps.setString(5, emp.getEstado());

            ps.executeUpdate();
            System.out.println("¡Empleado " + emp.getNombre() + " guardado con éxito!");

        } catch (SQLException e) {
            System.out.println("Error al insertar empleado: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public String[][] obtenerDatosParaTabla() {
        java.util.List<String[]> filas = new java.util.ArrayList<>();
        String sql = "SELECT * FROM empleados";
        try (Connection con = DriverManager.getConnection(url, usuario, clave);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                filas.add(new String[]{
                        String.valueOf(rs.getInt("id")),
                        rs.getString("nombre"),
                        rs.getString("cedula"),
                        rs.getString("tanda_labor"),
                        String.valueOf(rs.getDouble("porciento_comision"))
                });
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return filas.toArray(new String[0][0]);
    }
}