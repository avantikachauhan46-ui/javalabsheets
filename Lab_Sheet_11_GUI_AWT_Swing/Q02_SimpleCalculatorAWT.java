// Question 2: Create a Java AWT-based calculator with two TextFields, four Buttons (+, -, *, /), and result display handling division by zero.

import java.awt.*;
import java.awt.event.*;

public class Q02_SimpleCalculatorAWT extends Frame implements ActionListener {
    TextField tf1, tf2, tfResult;
    Button bAdd, bSub, bMul, bDiv;

    public Q02_SimpleCalculatorAWT() {
        setTitle("AWT Simple Calculator");
        setSize(350, 220);
        setLayout(new GridLayout(5, 2, 5, 5));

        add(new Label("Number 1:")); tf1 = new TextField(); add(tf1);
        add(new Label("Number 2:")); tf2 = new TextField(); add(tf2);

        bAdd = new Button("+"); bSub = new Button("-");
        bMul = new Button("*"); bDiv = new Button("/");
        bAdd.addActionListener(this); bSub.addActionListener(this);
        bMul.addActionListener(this); bDiv.addActionListener(this);

        add(bAdd); add(bSub); add(bMul); add(bDiv);
        add(new Label("Result:")); tfResult = new TextField(); tfResult.setEditable(false); add(tfResult);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) { dispose(); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double n1 = Double.parseDouble(tf1.getText());
            double n2 = Double.parseDouble(tf2.getText());
            if (e.getSource() == bAdd) tfResult.setText(String.valueOf(n1 + n2));
            else if (e.getSource() == bSub) tfResult.setText(String.valueOf(n1 - n2));
            else if (e.getSource() == bMul) tfResult.setText(String.valueOf(n1 * n2));
            else if (e.getSource() == bDiv) {
                if (n2 == 0) tfResult.setText("Error: Divide by Zero");
                else tfResult.setText(String.valueOf(n1 / n2));
            }
        } catch (NumberFormatException ex) {
            tfResult.setText("Invalid Input");
        }
    }

    public static void main(String[] args) {
        new Q02_SimpleCalculatorAWT();
    }
}
