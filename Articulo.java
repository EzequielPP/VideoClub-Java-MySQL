public class Articulo {
    private int id;
    private String titulo;
    private int idGenero;
    private String tipoArticulo;
    private String idioma;
    private double costoRenta;
    private int diasRenta;
    private String estado;

    public Articulo(int id, String titulo, int idGenero, String tipoArticulo, String idioma, double costoRenta, int diasRenta, String estado) {
        this.id = id;
        this.titulo = titulo;
        this.idGenero = idGenero;
        this.tipoArticulo = tipoArticulo;
        this.idioma = idioma;
        this.costoRenta = costoRenta;
        this.diasRenta = diasRenta;
        this.estado = estado;
    }

    // Getters necesarios para el DAO
    public String getTitulo() { return titulo; }
    public int getIdGenero() { return idGenero; }
    public String getTipoArticulo() { return tipoArticulo; }
    public String getIdioma() { return idioma; }
    public double getCostoRenta() { return costoRenta; }
    public int getDiasRenta() { return diasRenta; }
    public String getEstado() { return estado; }
}