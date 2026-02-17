package vista;

import controlador.ControladorPedidos;
import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private ControladorPedidos controlador;

    public VentanaPrincipal() {
        controlador = new ControladorPedidos();

        setTitle("SpeedFast - Gestión de Entregas");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(3,1));

        JButton btnRegistrar = new JButton("Registrar Pedido");
        JButton btnListar = new JButton("Listar Pedidos");
        JButton btnAsignar = new JButton("Asignar / Iniciar Entrega");

        add(btnRegistrar);
        add(btnListar);
        add(btnAsignar);

        btnRegistrar.addActionListener(e ->
                new VentanaRegistroPedido(controlador)
        );

        btnListar.addActionListener(e ->
                new VentanaListaPedidos(controlador)
        );

        setVisible(true);
    }
}
