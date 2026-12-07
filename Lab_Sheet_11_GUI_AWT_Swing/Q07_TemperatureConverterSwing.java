// Question 7: Create a Swing temperature converter with C-to-F and F-to-C radio buttons, Convert and Clear buttons, and input validation.

import javax.swing.*;
import java.awt.*;

public class Q07_TemperatureConverterSwing extends JFrame {
    public Q07_TemperatureConverterSwing() {
        setTitle("Temperature Converter");
        setSize(360, 200);
        setLayout(new GridLayout(4, 2, 5, 5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextField tfTemp = new JTextField();
        JRadioButton rbCtoF = new JRadioButton("Celsius to Fahrenheit", true);
        JRadioButton rbFtoC = new JRadioButton("Fahrenheit to Celsius");
        ButtonGroup bg = new ButtonGroup(); bg.add(rbCtoF); bg.add(rbFtoC);

        JButton btnConvert = new JButton("Convert");
        JButton btnClear = new JButton("Clear");
        JLabel lblResult = new JLabel("Result: -");

        add(new JLabel("Enter Temperature:")); add(tfTemp);
        add(rbCtoF); add(rbFtoC);
        add(btnConvert); add(btnClear);
        add(new JLabel("Converted Value:")); add(lblResult);

        btnConvert.addActionListener(e -> {
            try {
                double val = Double.parseDouble(tfTemp.getText());
                if (rbCtoF.isSelected()) {
                    double f = (val * 9.0 / 5.0) + 32;
                    lblResult.setText(String.format("%.2f F", f));
                } else {
                    double c = (val - 32) * 5.0 / 9.0;
                    lblResult.setText(String.format("%.2f C", c));
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid numeric temperature!");
            }
        });

        btnClear.addActionListener(e -> { tfTemp.setText(""); lblResult.setText("Result: -"); });
        setVisible(true);
    }

    public static void main(String[] args) {
        new Q07_TemperatureConverterSwing();
    }
}
