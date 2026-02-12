import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        // Opciones del Menú Principal
        String[] opciones = {
                "Gestionar Géneros",
                "Gestionar Elenco",
                "Gestionar Empleados",
                "Gestionar Clientes",
                "Gestionar Artículos",
                "VER REPORTES (Ventana)",
                "Salir"
        };

        while (true) {
            int seleccion = JOptionPane.showOptionDialog(
                    null, "SISTEMA DE VIDEO CLUB APEC\nSeleccione una gestión:",
                    "Menú Principal", JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]
            );

            // Salir del programa
            if (seleccion == 6 || seleccion == -1) {
                JOptionPane.showMessageDialog(null, "Cerrando sistema...");
                break;
            }

            switch (seleccion) {
                case 0: // GÉNEROS
                    String descG = JOptionPane.showInputDialog("Nombre del Género:");
                    if (descG != null && !descG.trim().isEmpty()) {
                        new GeneroDAO().insertar(new Genero(0, descG, "Activo"));
                        JOptionPane.showMessageDialog(null, "Género guardado.");
                    }
                    break;

                case 1: // ELENCO
                    String nomE = JOptionPane.showInputDialog("Nombre del Actor/Director:");
                    if (nomE != null && !nomE.trim().isEmpty()) {
                        new ElencoDAO().insertar(new Elenco(0, nomE, "Activo"));
                        JOptionPane.showMessageDialog(null, "Miembro del elenco guardado.");
                    }
                    break;

                case 2: // EMPLEADOS
                    try {
                        String n = JOptionPane.showInputDialog("Nombre:");
                        String c = JOptionPane.showInputDialog("Cédula:");
                        String t = JOptionPane.showInputDialog("Tanda:");
                        double com = Double.parseDouble(JOptionPane.showInputDialog("Comisión (%):"));
                        new EmpleadoDAO().insertar(new Empleado(0, n, c, t, com, "Activo"));
                        JOptionPane.showMessageDialog(null, "Empleado registrado.");
                    } catch (Exception e) { JOptionPane.showMessageDialog(null, "Error en los datos."); }
                    break;

                case 3: // CLIENTES
                    try {
                        String n = JOptionPane.showInputDialog("Nombre:");
                        String c = JOptionPane.showInputDialog("Cédula:");
                        String tar = JOptionPane.showInputDialog("Tarjeta:");
                        double lim = Double.parseDouble(JOptionPane.showInputDialog("Límite RD$:"));
                        new ClienteDAO().insertar(new Cliente(0, n, c, tar, lim, "Física", "Activo"));
                        JOptionPane.showMessageDialog(null, "Cliente registrado.");
                    } catch (Exception e) { JOptionPane.showMessageDialog(null, "Error en los datos."); }
                    break;

                case 4: // ARTÍCULOS
                    try {
                        String tit = JOptionPane.showInputDialog("Título:");
                        int idG = Integer.parseInt(JOptionPane.showInputDialog("ID Género (Ver en reportes):"));
                        String tipo = JOptionPane.showInputDialog("Tipo (Película/Juego):");
                        double cost = Double.parseDouble(JOptionPane.showInputDialog("Costo Renta:"));
                        new ArticuloDAO().insertar(new Articulo(0, tit, idG, tipo, "Español", cost, 3, "Activo"));
                        JOptionPane.showMessageDialog(null, "Artículo agregado al inventario.");
                    } catch (Exception e) { JOptionPane.showMessageDialog(null, "Error en los datos."); }
                    break;

                case 5: // REPORTE EN VENTANA (Seleccionable)
                    String[] tablas = {"Géneros", "Elenco", "Empleados", "Clientes", "Artículos"};
                    int reporteSel = JOptionPane.showOptionDialog(null, "¿Qué reporte desea visualizar?",
                            "Visor de Datos", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                            null, tablas, tablas[0]);

                    if (reporteSel == 0) { // Reporte Géneros
                        String[] cols = {"ID", "Descripción", "Estado"};
                        String[][] datos = new GeneroDAO().obtenerDatosParaTabla();
                        VisualizadorReportes.mostrarTabla("Reporte de Géneros", cols, datos);
                    }
                    else if (reporteSel == 1) { // Reporte Elenco
                        String[] cols = {"ID", "Nombre", "Estado"};
                        String[][] datos = new ElencoDAO().obtenerDatosParaTabla(); // Asegúrate de haber añadido el método a ElencoDAO
                        VisualizadorReportes.mostrarTabla("Reporte de Elenco", cols, datos);
                    }
                    else if (reporteSel == 2) { // Reporte Empleados
                        String[] cols = {"ID", "Nombre", "Cédula", "Tanda", "Comisión %"};
                        String[][] datos = new EmpleadoDAO().obtenerDatosParaTabla();
                        VisualizadorReportes.mostrarTabla("Reporte de Empleados", cols, datos);
                    }
                    else if (reporteSel == 3) { // Reporte Clientes
                        String[] cols = {"ID", "Nombre", "Cédula", "Límite RD$", "Persona"};
                        String[][] datos = new ClienteDAO().obtenerDatosParaTabla();
                        VisualizadorReportes.mostrarTabla("Reporte de Clientes", cols, datos);
                    }
                    else if (reporteSel == 4) { // Reporte Artículos
                        String[] cols = {"ID", "Título", "Género ID", "Tipo", "Costo"};
                        String[][] datos = new ArticuloDAO().obtenerDatosParaTabla();
                        VisualizadorReportes.mostrarTabla("Reporte de Artículos", cols, datos);
                    }
                    break;
            }
        }
    }
}