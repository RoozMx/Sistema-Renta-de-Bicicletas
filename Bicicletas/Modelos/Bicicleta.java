package Modelos;

public class Bicicleta {

    private int idBicicleta;
    private String codigo;
    private int idTipo;
    private String modelo;
    private String color;
    private double precioHora;
    private String estado;

    public Bicicleta() {
    }

    public Bicicleta(
            int idBicicleta,
            String codigo,
            int idTipo,
            String modelo,
            String color,
            double precioHora,
            String estado
    ) {

        this.idBicicleta = idBicicleta;
        this.codigo = codigo;
        this.idTipo = idTipo;
        this.modelo = modelo;
        this.color = color;
        this.precioHora = precioHora;
        this.estado = estado;
    }

    public int getIdBicicleta() {
        return idBicicleta;
    }

    public void setIdBicicleta(int idBicicleta) {
        this.idBicicleta = idBicicleta;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public int getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(int idTipo) {
        this.idTipo = idTipo;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrecioHora() {
        return precioHora;
    }

    public void setPrecioHora(double precioHora) {
        this.precioHora = precioHora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}