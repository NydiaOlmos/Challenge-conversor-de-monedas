package com.naomi.gui;

import com.naomi.conversiones.Conversion;
import com.naomi.conversiones.ConversorMoneda;
import com.naomi.conversiones.GeneradorJson;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;


public class InterfazGui {
    private final ArrayList<String> monedasCode;

    public InterfazGui() throws IOException {
        this.monedasCode = new GeneradorJson("monedas.json").listaCodigos();
    }

    public void mostrarInterfaz() {
        // Crear el marco principal
        JFrame frame = new JFrame("Conversor de monedas");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(4, 1, 10, 10)); // 4 filas, 1 columna, espacio entre componentes

        // Primera fila: Título
        JLabel titulo = new JLabel("Conversor de monedas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        frame.add(titulo);

        // Segunda fila: códigos
        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JComboBox<String> base = new JComboBox<>();
        JComboBox<String> target = new JComboBox<>();
        for (String code : monedasCode) {
            base.addItem(code);
            target.addItem(code);
        }
        fila2.add(base);
        fila2.add(target);
        frame.add(fila2);

        // Tercera fila: Double input con su label
        JPanel fila3 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JLabel labelDouble = new JLabel("Cantidad:");
        JTextField inputDouble = new JTextField(10);

        fila3.add(labelDouble);
        fila3.add(inputDouble);
        frame.add(fila3);

        // Cuarta fila: Botón
        JButton boton = new JButton("Convertir");
        boton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Mostrar popup al presionar el botón
                try {
                    ConversorMoneda conversorMoneda = new ConversorMoneda();

                    Conversion moneda = conversorMoneda.conversor((String) base.getSelectedItem(),
                            (String) target.getSelectedItem(),
                            Double.parseDouble(inputDouble.getText()));

                    JOptionPane.showMessageDialog(frame, moneda, "Resultado", JOptionPane.INFORMATION_MESSAGE);

                    System.out.println(moneda.historial());
                    new GeneradorJson("historial.json").guardarHistorial(moneda.historial());
                } catch (Exception error){
                    System.out.println("Debes de llenar todos los campos.");
                }
            }
        });

        frame.add(boton);

        // Mostrar la ventana
        frame.setLocationRelativeTo(null); // Centrar en pantalla
        frame.setVisible(true);
    }
}
