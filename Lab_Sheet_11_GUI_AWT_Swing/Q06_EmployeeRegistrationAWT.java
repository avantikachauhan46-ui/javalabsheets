// Question 6: Create an AWT Employee Registration Form with Employee ID, Name, Department Choice, Designation, Salary, Gender CheckboxGroup, Submit and Clear buttons.

import java.awt.*;
import java.awt.event.*;

public class Q06_EmployeeRegistrationAWT extends Frame implements ActionListener {
    TextField tfId, tfName, tfDesig, tfSalary;
    Choice chDept;
    CheckboxGroup cbg;
    Button btnSubmit, btnClear;
    TextArea taDisplay;

    public Q06_EmployeeRegistrationAWT() {
        setTitle("Employee Registration - AWT");
        setSize(450, 420);
        setLayout(new GridLayout(8, 2, 5, 5));

        add(new Label("Employee ID:")); tfId = new TextField(); add(tfId);
        add(new Label("Name:")); tfName = new TextField(); add(tfName);

        add(new Label("Department:"));
        chDept = new Choice();
        chDept.add("IT"); chDept.add("HR"); chDept.add("Finance"); chDept.add("R&D");
        add(chDept);

        add(new Label("Designation:")); tfDesig = new TextField(); add(tfDesig);
        add(new Label("Salary:")); tfSalary = new TextField(); add(tfSalary);

        add(new Label("Gender:"));
        Panel pGen = new Panel();
        cbg = new CheckboxGroup();
        pGen.add(new Checkbox("Male", cbg, true));
        pGen.add(new Checkbox("Female", cbg, false));
        add(pGen);

        btnSubmit = new Button("Submit"); btnClear = new Button("Clear");
        btnSubmit.addActionListener(this); btnClear.addActionListener(this);
        add(btnSubmit); add(btnClear);

        add(new Label("Employee Record:"));
        taDisplay = new TextArea(3, 25); add(taDisplay);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) { dispose(); }
        });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSubmit) {
            taDisplay.setText("ID: " + tfId.getText() + " | Name: " + tfName.getText() +
                "
Dept: " + chDept.getSelectedItem() + " | Desig: " + tfDesig.getText() +
                "
Salary: " + tfSalary.getText() + " | Gender: " + cbg.getSelectedCheckbox().getLabel());
        } else {
            tfId.setText(""); tfName.setText(""); tfDesig.setText(""); tfSalary.setText(""); taDisplay.setText("");
        }
    }

    public static void main(String[] args) {
        new Q06_EmployeeRegistrationAWT();
    }
}
