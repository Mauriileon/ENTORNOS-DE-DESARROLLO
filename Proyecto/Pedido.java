package Proyecto;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Pedido {

    private Cliente cliente;
    private Producto producto;
    private int cantidad;
    private ArrayList<Producto> productos;

    public Pedido(Cliente cliente, Producto producto, int cantidad) {
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
        this.productos = new ArrayList<>();

    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void eliminarProducto(Producto producto) {
        productos.remove(producto);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void calcularTotal() {
        double total = producto.getPrecio() * cantidad;
        System.out.println("Total del pedido: " + total);
    }

    public void resumenPedido() {
        System.out.println("Resumen del Pedido:");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio Unitario: " + producto.getPrecio());
        System.out.println("Total: " + (producto.getPrecio() * cantidad));
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "cliente=" + cliente +
                ", producto=" + producto +
                ", cantidad=" + cantidad +
                '}';
    }
}
