package model;

public class Cliente {

    private String nombre;
    private Producto[] productos;

    public Cliente(String nombre, Producto[] productos) {
        this.nombre = nombre;
        this.productos = productos;
    }

    public String getNombre() {
        return nombre;
    }

    public Producto[] getProductos() {
        return productos;
    }
}

