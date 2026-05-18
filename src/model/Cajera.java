package model;

import javax.swing.JTextArea;

public class Cajera extends Thread {

    private String nombre;
    private Cliente cliente;
    private JTextArea area;
  

    public Cajera(String nombre, Cliente cliente,
                  JTextArea area, long tiempoInicial) {

        this.nombre = nombre;
        this.cliente = cliente;
        this.area = area;
        
    }

    @Override
    public void run() {

        area.append("\n====================================\n");
        area.append("Caja " + nombre +
                " atiende a " + cliente.getNombre() + "\n\n");

        double total = 0;
        int tiempoTotal = 0;

        for (Producto producto : cliente.getProductos()) {

            try {
                Thread.sleep(producto.getTiempoProcesamiento() * 1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            total += producto.getPrecio();
            tiempoTotal += producto.getTiempoProcesamiento();

            area.append("Caja: " + nombre + "\n");
            area.append("Cliente: " + cliente.getNombre() + "\n");
            area.append("Producto: " + producto.getNombre() + "\n");
            area.append("Precio: $" + producto.getPrecio() + "\n");
            area.append("Tiempo proceso: " +
                    producto.getTiempoProcesamiento() +
                    " segundos\n");

            area.append("------------------------------\n");
        }

        

        area.append("TOTAL COMPRA: $" + total + "\n");

        area.append("Tiempo total real: " +
                tiempoTotal + " segundos\n");

        area.append("====================================\n");
    }
}
