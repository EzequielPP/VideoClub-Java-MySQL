import javax.swing.JOptionPane; // Para que salga una ventana
import java.sql.Connection;
import java.sql.DriverManager;

public class PruebaConexion {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/VideoClub_APEC";
        String usuario = "root";
        String clave = "1234"; // Pon tu clave real

        try {
            Connection con = DriverManager.getConnection(url, usuario, clave);
            if (con != null) {
                // Esto hará que salte una ventana en tu Windows
                JOptionPane.showMessageDialog(null, "¡CONEXIÓN EXITOSA!\nEl sistema de Video Club está listo.");
                con.close();
            }
        } catch (Exception e) {
            // Si falla, también saltará una ventana con el error
            JOptionPane.showMessageDialog(null, "ERROR DE CONEXIÓN:\n" + e.getMessage());
        }
    }
}