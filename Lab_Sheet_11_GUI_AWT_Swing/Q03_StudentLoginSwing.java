// Question 3: Create a Swing login form with JTextField, JPasswordField, Login and Reset buttons, displaying result using JOptionPane.

import javax.swing.*;
import java.awt.*;

public class Q03_StudentLoginSwing extends JFrame {
    public Q03_StudentLoginSwing() {
        setTitle("Student Login Form");
        setSize(340, 180);
        setLayout(new GridLayout(3, 2, 8, 8));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextField tfUser = new JTextField();
        JPasswordField pfPass = new JPasswordField();
        JButton btnLogin = new JButton("Login");
        JButton btnReset = new JButton("Reset");

        add(new JLabel("Username:")); add(tfUser);
        add(new JLabel("Password:")); add(pfPass);
        add(btnLogin); add(btnReset);

        btnLogin.addActionListener(e -> {
            String user = tfUser.getText();
            String pass = new String(pfPass.getPassword());
            if (user.equals("avantika") && pass.equals("coer123")) {
                JOptionPane.showMessageDialog(this, "Login Successful! Welcome " + user);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnReset.addActionListener(e -> {
            tfUser.setText("");
            pfPass.setText("");
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Q03_StudentLoginSwing();
    }
}
