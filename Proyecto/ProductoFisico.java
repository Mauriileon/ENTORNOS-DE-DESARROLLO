package Proyecto;

public class ProductoFisico extends Producto {

    double peso;
    String costeEnvio;

    public ProductoFisico(String nombre, double precio, double peso, String costeEnvio) {
        super(nombre, precio);
        this.peso = peso;
        this.costeEnvio = costeEnvio;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getCosteEnvio() {
        return costeEnvio;
    }

    public void setCosteEnvio(String costeEnvio) {
        this.costeEnvio = costeEnvio;
    }

    @Override
    public String toString() {
        return "ProductoFisico{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", peso=" + peso +
                ", coste envio='" + costeEnvio + '\'' +
                '}';
    }
}