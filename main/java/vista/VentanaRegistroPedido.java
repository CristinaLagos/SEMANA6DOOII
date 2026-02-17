package vista;

import controlador.ControladorPedidos;
import modelo.Pedido;

import javax.swing.*;
import java.awt.*;

public class VentanaRegistroPedido extends JFrame {

    public VentanaRegistroPedido(ControladorPedidos controlador) {

        setTitle("Registrar Pedido");
        setSize(300,250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4,2));

        JLabel lblId = new JLabel("ID:");
        JTextField txtId = new JTextField();

        JLabel lblDireccion = new JLabel("Dirección:");
        JTextField txtDireccion = new JTextField();

        JLabel lblTipo = new JLabel("Tipo:");
        JComboBox<String> comboTipo = new JComboBox<>(
                new String[]{"Comida","Encomienda","Express"}
        );

        JButton btnGuardar = new JButton("Guardar");

        add(lblId);
        add(txtId);
        add(lblDireccion);
        add(txtDireccion);
        add(lblTipo);
        add(comboTipo);
        add(new JLabel());
        add(btnGuardar);

        btnGuardar.addActionListener(e -> {

            if(txtId.getText().isEmpty() || txtDireccion.getText().isEmpty()){
                JOptionPane.showMessageDialog(this,
                        "Debe completar todos los campos");
                return;
            }

            Pedido pedido = new Pedido(
                    txtId.getText(),
                    txtDireccion.getText(),
                    comboTipo.getSelectedItem().toString()
            );

            controlador.agregarPedido(pedido);

            JOptionPane.showMessageDialog(this,
                    "Pedido registrado correctamente");

            dispose();
        });

        setVisible(true);
    }
}
