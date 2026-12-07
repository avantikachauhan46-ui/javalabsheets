// Question 4: Create a Swing application accepting marks for English, Mathematics, Java, DBMS and Computer Networks, displaying total, percentage, grade and pass/fail.

import javax.swing.*;
import java.awt.*;

public class Q04_StudentMarksheetSwing extends JFrame {
    public Q04_StudentMarksheetSwing() {
        setTitle("Student Marksheet GUI");
        setSize(380, 320);
        setLayout(new GridLayout(7, 2, 5, 5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextField[] fields = new JTextField[5];
        String[] subjects = {"English:", "Mathematics:", "Java:", "DBMS:", "Computer Networks:"};
        for (int i = 0; i < 5; i++) {
            add(new JLabel(subjects[i]));
            fields[i] = new JTextField();
            add(fields[i]);
        }

        JButton btnCalc = new JButton("Calculate Result");
        JLabel lblResult = new JLabel("Result will appear here");
        add(btnCalc); add(lblResult);

        btnCalc.addActionListener(e -> {
            try {
                double total = 0;
                boolean pass = true;
                for (JTextField f : fields) {
                    double m = Double.parseDouble(f.getText());
                    if (m < 40) pass = false;
                    total += m;
                }
                double pct = total / 5.0;
                String grade = pct >= 90 ? "A+" : pct >= 75 ? "A" : pct >= 60 ? "B" : pct >= 40 ? "C" : "F";
                String status = pass ? "PASS" : "FAIL";
                lblResult.setText("Total: " + total + " | " + pct + "% | " + grade + " (" + status + ")");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric marks.");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Q04_StudentMarksheetSwing();
    }
}
