// Question 5: Create a Swing GUI with Student Name, Course JComboBox, Gender JRadioButton, Subjects JCheckBox, Submit and Reset buttons.

import javax.swing.*;
import java.awt.*;

public class Q05_CourseSelectionSwing extends JFrame {
    public Q05_CourseSelectionSwing() {
        setTitle("Course Selection Form");
        setSize(400, 280);
        setLayout(new GridLayout(5, 2, 5, 5));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextField tfName = new JTextField();
        JComboBox<String> cbCourse = new JComboBox<>(new String[]{"BCA", "MCA", "B.Tech CSE", "B.Sc IT"});
        JRadioButton rbMale = new JRadioButton("Male");
        JRadioButton rbFemale = new JRadioButton("Female", true);
        ButtonGroup bg = new ButtonGroup(); bg.add(rbMale); bg.add(rbFemale);
        JPanel pGender = new JPanel(); pGender.add(rbMale); pGender.add(rbFemale);

        JCheckBox chkJava = new JCheckBox("Java", true);
        JCheckBox chkAI = new JCheckBox("AI & ML", true);
        JCheckBox chkCloud = new JCheckBox("Cloud");
        JPanel pSub = new JPanel(); pSub.add(chkJava); pSub.add(chkAI); pSub.add(chkCloud);

        JButton btnSubmit = new JButton("Submit");
        JButton btnReset = new JButton("Reset");

        add(new JLabel("Student Name:")); add(tfName);
        add(new JLabel("Course:")); add(cbCourse);
        add(new JLabel("Gender:")); add(pGender);
        add(new JLabel("Subjects:")); add(pSub);
        add(btnSubmit); add(btnReset);

        btnSubmit.addActionListener(e -> {
            String gender = rbMale.isSelected() ? "Male" : "Female";
            String subs = (chkJava.isSelected() ? "Java " : "") + (chkAI.isSelected() ? "AI&ML " : "") + (chkCloud.isSelected() ? "Cloud" : "");
            JOptionPane.showMessageDialog(this, "Name: " + tfName.getText() + "
Course: " + cbCourse.getSelectedItem() + "
Gender: " + gender + "
Subjects: " + subs);
        });

        btnReset.addActionListener(e -> {
            tfName.setText("");
            chkJava.setSelected(false); chkAI.setSelected(false); chkCloud.setSelected(false);
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Q05_CourseSelectionSwing();
    }
}
