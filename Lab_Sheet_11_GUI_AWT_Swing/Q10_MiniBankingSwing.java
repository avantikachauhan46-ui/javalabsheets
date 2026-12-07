// Question 10: Create a Swing Mini Banking Application with Account Number, Customer Name, Current Balance, Amount and Deposit, Withdraw, Check Balance and Clear buttons.

import javax.swing.*;
import java.awt.*;

public class Q10_MiniBankingSwing extends JFrame {
    private double balance = 10000.0;

    public Q10_MiniBankingSwing() {
        setTitle("Mini Banking Application");
        setSize(420, 280);
        setLayout(new GridLayout(6, 2, 5, 5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextField tfAccNo = new JTextField("SB100201");
        JTextField tfName = new JTextField("Avantika Chauhan");
        JTextField tfBalance = new JTextField(String.valueOf(balance));
        tfBalance.setEditable(false);
        JTextField tfAmount = new JTextField();

        JButton btnDeposit = new JButton("Deposit");
        JButton btnWithdraw = new JButton("Withdraw");
        JButton btnCheck = new JButton("Check Balance");
        JButton btnClear = new JButton("Clear");

        add(new JLabel("Account Number:")); add(tfAccNo);
        add(new JLabel("Customer Name:")); add(tfName);
        add(new JLabel("Current Balance:")); add(tfBalance);
        add(new JLabel("Transaction Amount:")); add(tfAmount);
        add(btnDeposit); add(btnWithdraw);
        add(btnCheck); add(btnClear);

        btnDeposit.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(tfAmount.getText());
                if (amt <= 0) throw new NumberFormatException();
                balance += amt;
                tfBalance.setText(String.valueOf(balance));
                JOptionPane.showMessageDialog(this, "Deposited Rs. " + amt + "
New Balance: Rs. " + balance);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid positive amount.");
            }
        });

        btnWithdraw.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(tfAmount.getText());
                if (amt <= 0) {
                    JOptionPane.showMessageDialog(this, "Enter a positive amount.");
                } else if (amt > balance) {
                    JOptionPane.showMessageDialog(this, "Insufficient Balance!", "Warning", JOptionPane.WARNING_MESSAGE);
                } else {
                    balance -= amt;
                    tfBalance.setText(String.valueOf(balance));
                    JOptionPane.showMessageDialog(this, "Withdrawn Rs. " + amt + "
Remaining Balance: Rs. " + balance);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid numeric amount.");
            }
        });

        btnCheck.addActionListener(e -> JOptionPane.showMessageDialog(this, "Account: " + tfAccNo.getText() + "
Available Balance: Rs. " + balance));
        btnClear.addActionListener(e -> tfAmount.setText(""));

        setVisible(true);
    }

    public static void main(String[] args) {
        new Q10_MiniBankingSwing();
    }
}
