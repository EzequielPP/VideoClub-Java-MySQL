import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VisualizadorReportes {
    public static void mostrarTabla(String titulo, String[] columnas, String[][] datos) {
        JFrame frame = new JFrame(titulo);
        JTable tabla = new JTable(datos, columnas);
        JScrollPane scroll = new JScrollPane(tabla);

        frame.add(scroll);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null); // Centrar ventana
        frame.setVisible(true);
    }
}