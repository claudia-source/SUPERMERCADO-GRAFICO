package view;

import model.*;

import javax.swing.*;
import java.awt.*;

public class VentanaSupermercado extends JFrame {

    private JTextArea area;

    public VentanaSupermercado() {

        setTitle("Simulación Supermercado - Concurrencia Java");
        setSize(850, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel(
                "SIMULACIÓN DE CAJAS DE SUPERMERCADO",
                JLabel.CENTER);
                titulo.setForeground(Color.BLACK);
                titulo.setOpaque(true);
                titulo.setBackground(Color.WHITE);

        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));
      

        add(titulo, BorderLayout.NORTH);

        area = new JTextArea();
        area.setBackground(Color.BLACK);
        area.setForeground(Color.GREEN);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 17));

        JScrollPane scroll = new JScrollPane(area);

        add(scroll, BorderLayout.CENTER);

        JButton btnIniciar = new JButton("INICIAR SIMULACIÓN");
        btnIniciar.setBackground(Color.WHITE);
        btnIniciar.setForeground(Color.BLACK);
        btnIniciar.setFont(new Font("Arial", Font.BOLD, 20));

        add(btnIniciar, BorderLayout.SOUTH);

        btnIniciar.addActionListener(e -> iniciarSimulacion());

        setVisible(true);
    }

   private void iniciarSimulacion() {

    area.setText("");

    int cantidadCajas = Integer.parseInt(
            JOptionPane.showInputDialog(
                    this,
                    "¿Cuántas cajas desea crear?"));

    long tiempoInicial = System.currentTimeMillis();

    for (int c = 0; c < cantidadCajas; c++) {

        String nombreCaja = JOptionPane.showInputDialog(
                this,
                "Nombre del operador de caja " + (c + 1));

        String nombreCliente = JOptionPane.showInputDialog(
                this,
                "Nombre del cliente de la caja "
                        + nombreCaja);

        int cantidadProductos = Integer.parseInt(
                JOptionPane.showInputDialog(
                        this,
                        "¿Cuántos productos llevará el cliente?"));

        Producto[] productos = new Producto[cantidadProductos];

        for (int i = 0; i < cantidadProductos; i++) {

            String nombreProducto = JOptionPane.showInputDialog(
                    this,
                    "Nombre del producto " + (i + 1));

            double precio = Double.parseDouble(
                    JOptionPane.showInputDialog(
                            this,
                            "Precio del producto " + (i + 1)));

            int tiempo = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            this,
                            "Tiempo de procesamiento (segundos)"));

            productos[i] = new Producto(
                    nombreProducto,
                    precio,
                    tiempo);
        }

        Cliente cliente = new Cliente(nombreCliente, productos);

        Cajera cajera = new Cajera(
                nombreCaja,
                cliente,
                area,
                tiempoInicial);

        cajera.start();
    }
 }

}
