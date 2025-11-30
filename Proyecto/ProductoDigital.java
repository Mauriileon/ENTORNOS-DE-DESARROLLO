package Proyecto;

public class ProductoDigital extends Producto {

    double tamañoMB;

    public ProductoDigital(String nombre, double precio, String formato, double tamañoMB) {
        super(nombre, precio);
        this.tamañoMB = tamañoMB;
    }

    public double getTamañoMB() {
        return tamañoMB;
    }

    public void setTamañoMB(double tamañoMB) {
        this.tamañoMB = tamañoMB;
    }

    @Override
    public String toString() {
        return "ProductoDigital{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", Tamaño Descarga=" + tamañoMB +
                '}';
    }

}
