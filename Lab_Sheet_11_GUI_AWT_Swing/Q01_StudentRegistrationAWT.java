// Question 1: Create a Java AWT application to design a Student Registration Form with Name, Roll No, Course, Gender Checkbox, Semester Choice, Submit and Reset buttons.

import java.awt.*;
import java.awt.event.*;

public class Q01_StudentRegistrationAWT extends Frame implements ActionListener {
    TextField tfName, tfRoll, tfCourse;
    Checkbox cbMale, cbFemale;
    CheckboxGroup cbgGender;
    Choice chSemester;
    Button btnSubmit, btnReset;
    TextArea taOutput;

    public Q01_StudentRegistrationAWT() {
        setTitle("Student Registration Form - AWT");
        setSize(420, 400);
        setLayout(new GridLayout(7, 2, 5, 5));

        add(new Label("Student Name:"));
        tfName = new TextField(); add(tfName);

        add(new Label("Roll Number:"));
        tfRoll = new TextField(); add(tfRoll);

        add(new Label("Course:"));
        tfCourse = new TextField(); add(tfCourse);

        add(new Label("Gender:"));
        Panel pGender = new Panel();
        cbgGender = new CheckboxGroup();
        cbMale = new Checkbox("Male", cbgGender, false);
        cbFemale = new Checkbox("Female", cbgGender, true);
        pGender.add(cbMale); pGender.add(cbFemale);
        add(pGender);

        add(new Label("Semester:"));
        chSemester = new Choice();
        for (int i = 1; i <= 6; i++) chSemester.add("Semester " + i);
        add(chSemester);

        btnSubmit = new Button("Submit");
        btnReset = new Button("Reset");
        btnSubmit.addActionListener(this);
        btnReset.addActionListener(this);
        add(btnSubmit); add(btnReset);

        add(new Label("Submitted Info:"));
        taOutput = new TextArea(3, 20);
        add(taOutput);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) { dispose(); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            String gender = cbgGender.getSelectedCheckbox().getLabel();
            taOutput.setText("Name: " + tfName.getText() + "
Roll: " + tfRoll.getText() +
                "
Course: " + tfCourse.getText() + " | " + gender + " | " + chSemester.getSelectedItem());
        } else if (e.getSource() == btnReset) {
            tfName.setText(""); tfRoll.setText(""); tfCourse.setText(""); taOutput.setText("");
        }
    }

    public static void main(String[] args) {
        new Q01_StudentRegistrationAWT();
    }
}
