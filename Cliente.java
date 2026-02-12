public class Cliente {
    private int id;
    private String nombre;
    private String cedula;
    private String tarjetaCR;
    private double limiteCredito;
    private String tipoPersona; // Física o Jurídica
    private String estado;

    public Cliente(int id, String nombre, String cedula, String tarjetaCR, double limiteCredito, String tipoPersona, String estado) {
        this.id = id;
        this.nombre = nombre;
        this.cedula = cedula;
        this.tarjetaCR = tarjetaCR;
        this.limiteCredito = limiteCredito;
        this.tipoPersona = tipoPersona;
        this.estado = estado;
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public String getTarjetaCR() { return tarjetaCR; }
    public void setTarjetaCR(String tarjetaCR) { this.tarjetaCR = tarjetaCR; }
    public double getLimiteCredito() { return limiteCredito; }
    public void setLimiteCredito(double limiteCredito) { this.limiteCredito = limiteCredito; }
    public String getTipoPersona() { return tipoPersona; }
    public void setTipoPersona(String tipoPersona) { this.tipoPersona = tipoPersona; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}