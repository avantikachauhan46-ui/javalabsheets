// Question 9: Create a Swing Student Feedback Form with Name, Roll No, Course, rating radio buttons, feedback checkboxes, Comments JTextArea, Submit and Reset.

import javax.swing.*;
import java.awt.*;

public class Q09_StudentFeedbackSwing extends JFrame {
    public Q09_StudentFeedbackSwing() {
        setTitle("Student Feedback Form");
        setSize(450, 380);
        setLayout(new GridLayout(7, 2, 5, 5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextField tfName = new JTextField();
        JTextField tfRoll = new JTextField();
        JTextField tfCourse = new JTextField();

        JRadioButton rbExc = new JRadioButton("Excellent", true);
        JRadioButton rbGood = new JRadioButton("Good");
        JRadioButton rbAvg = new JRadioButton("Average");
        ButtonGroup bg = new ButtonGroup(); bg.add(rbExc); bg.add(rbGood); bg.add(rbAvg);
        JPanel pRating = new JPanel(); pRating.add(rbExc); pRating.add(rbGood); pRating.add(rbAvg);

        JCheckBox cbTeach = new JCheckBox("Teaching", true);
        JCheckBox cbLab = new JCheckBox("Laboratory", true);
        JCheckBox cbMat = new JCheckBox("Course Material");
        JPanel pChecks = new JPanel(); pChecks.add(cbTeach); pChecks.add(cbLab); pChecks.add(cbMat);

        JTextArea taComments = new JTextArea(2, 20);
        JButton btnSubmit = new JButton("Submit");
        JButton btnReset = new JButton("Reset");

        add(new JLabel("Student Name:")); add(tfName);
        add(new JLabel("Roll Number:")); add(tfRoll);
        add(new JLabel("Course:")); add(tfCourse);
        add(new JLabel("Overall Rating:")); add(pRating);
        add(new JLabel("Liked Aspects:")); add(pChecks);
        add(new JLabel("Comments:")); add(new JScrollPane(taComments));
        add(btnSubmit); add(btnReset);

        btnSubmit.addActionListener(e -> {
            String rating = rbExc.isSelected() ? "Excellent" : rbGood.isSelected() ? "Good" : "Average";
            JOptionPane.showMessageDialog(this, "Feedback Submitted!
Student: " + tfName.getText() +
                " (" + tfRoll.getText() + ")
Rating: " + rating + "
Comments: " + taComments.getText());
        });

        btnReset.addActionListener(e -> {
            tfName.setText(""); tfRoll.setText(""); tfCourse.setText(""); taComments.setText("");
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Q09_StudentFeedbackSwing();
    }
}
