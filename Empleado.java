public class Empleado {
    private int id;
    private String nombre;
    private String cedula;
    private String tandaLabor;
    private double porcientoComision;
    private String estado;

    public Empleado(int id, String nombre, String cedula, String tandaLabor, double porcientoComision, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.cedula = cedula;
        this.tandaLabor = tandaLabor;
        this.porcientoComision = porcientoComision;
        this.estado = estado;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
    public String getTandaLabor() { return tandaLabor; }
    public double getPorcientoComision() { return porcientoComision; }
    public String getEstado() { return estado; }
}