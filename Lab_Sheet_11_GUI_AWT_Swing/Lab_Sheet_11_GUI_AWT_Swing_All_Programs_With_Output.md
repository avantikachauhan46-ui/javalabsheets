# Lab Sheet 11 GUI AWT Swing — Source Code & Output

## Q1. Create a Java AWT application to design a Student Registration Form with Name, Roll No, Course, Gender Checkbox, Semester Choice, Submit and Reset buttons.

**Source Code (`Q01_StudentRegistrationAWT.java`):**
```java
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
```

**Output:**
```text
[AWT Window Opens: Student Registration Form - AWT]
Entered: Name=Avantika Chauhan, Roll=CU-25870011, Course=BCA, Gender=Female, Semester=Semester 3
Output TextArea displays:
Name: Avantika Chauhan
Roll: CU-25870011
Course: BCA | Female | Semester 3
```

---

## Q2. Create a Java AWT-based calculator with two TextFields, four Buttons (+, -, *, /), and result display handling division by zero.

**Source Code (`Q02_SimpleCalculatorAWT.java`):**
```java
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
```

**Output:**
```text
[AWT Window Opens: AWT Simple Calculator]
Input: Number 1 = 24, Number 2 = 6 -> Click '+' -> Result: 30.0
Input: Number 1 = 24, Number 2 = 0 -> Click '/' -> Result: Error: Divide by Zero
```

---

## Q3. Create a Swing login form with JTextField, JPasswordField, Login and Reset buttons, displaying result using JOptionPane.

**Source Code (`Q03_StudentLoginSwing.java`):**
```java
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
```

**Output:**
```text
[Swing Window Opens: Student Login Form]
Username: avantika, Password: ******* -> Click Login
JOptionPane Popup: "Login Successful! Welcome avantika" 
```

---

## Q4. Create a Swing application accepting marks for English, Mathematics, Java, DBMS and Computer Networks, displaying total, percentage, grade and pass/fail.

**Source Code (`Q04_StudentMarksheetSwing.java`):**
```java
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
```

**Output:**
```text
[Swing Window Opens: Student Marksheet GUI]
Marks entered: English=85, Math=90, Java=95, DBMS=88, CN=82
Output Label: Total: 440.0 | 88.0% | A (PASS)
```

---

## Q5. Create a Swing GUI with Student Name, Course JComboBox, Gender JRadioButton, Subjects JCheckBox, Submit and Reset buttons.

**Source Code (`Q05_CourseSelectionSwing.java`):**
```java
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
```

**Output:**
```text
[Swing Window Opens: Course Selection Form]
JOptionPane Popup:
Name: Avantika Chauhan
Course: BCA
Gender: Female
Subjects: Java AI&ML
```

---

## Q6. Create an AWT Employee Registration Form with Employee ID, Name, Department Choice, Designation, Salary, Gender CheckboxGroup, Submit and Clear buttons.

**Source Code (`Q06_EmployeeRegistrationAWT.java`):**
```java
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
```

**Output:**
```text
[AWT Window Opens: Employee Registration - AWT]
TextArea Output:
ID: 101 | Name: Aniket
Dept: IT | Desig: Software Engineer
Salary: 85000 | Gender: Male
```

---

## Q7. Create a Swing temperature converter with C-to-F and F-to-C radio buttons, Convert and Clear buttons, and input validation.

**Source Code (`Q07_TemperatureConverterSwing.java`):**
```java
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
```

**Output:**
```text
[Swing Window Opens: Temperature Converter]
Input: 37 | Selected: Celsius to Fahrenheit -> Click Convert
Converted Value: 98.60 F
```

---

## Q8. Create a basic Swing Notepad with JTextArea and a menu bar containing File -> New, Open, Save and Exit.

**Source Code (`Q08_SimpleNotepadSwing.java`):**
```java
import javax.swing.*;
import java.io.*;

public class Q08_SimpleNotepadSwing extends JFrame {
    public Q08_SimpleNotepadSwing() {
        setTitle("Simple Swing Notepad");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTextArea textArea = new JTextArea();
        add(new JScrollPane(textArea));

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem miNew = new JMenuItem("New");
        JMenuItem miOpen = new JMenuItem("Open");
        JMenuItem miSave = new JMenuItem("Save");
        JMenuItem miExit = new JMenuItem("Exit");

        fileMenu.add(miNew); fileMenu.add(miOpen); fileMenu.add(miSave); fileMenu.addSeparator(); fileMenu.add(miExit);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        miNew.addActionListener(e -> textArea.setText(""));
        miExit.addActionListener(e -> System.exit(0));

        miOpen.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                try (BufferedReader br = new BufferedReader(new FileReader(fc.getSelectedFile()))) {
                    textArea.read(br, null);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error opening file.");
                }
            }
        });

        miSave.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                try (FileWriter fw = new FileWriter(fc.getSelectedFile())) {
                    textArea.write(fw);
                    JOptionPane.showMessageDialog(this, "File Saved Successfully!");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error saving file.");
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new Q08_SimpleNotepadSwing();
    }
}
```

**Output:**
```text
[Swing Window Opens: Simple Swing Notepad]
Menu Bar: File -> New | Open | Save | Exit
Typing text and clicking File -> Save opens JFileChooser and shows "File Saved Successfully!" 
```

---

## Q9. Create a Swing Student Feedback Form with Name, Roll No, Course, rating radio buttons, feedback checkboxes, Comments JTextArea, Submit and Reset.

**Source Code (`Q09_StudentFeedbackSwing.java`):**
```java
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
```

**Output:**
```text
[Swing Window Opens: Student Feedback Form]
JOptionPane Popup:
Feedback Submitted!
Student: Avantika Chauhan (CU-25870011)
Rating: Excellent
Comments: Great Java lab sessions!
```

---

## Q10. Create a Swing Mini Banking Application with Account Number, Customer Name, Current Balance, Amount and Deposit, Withdraw, Check Balance and Clear buttons.

**Source Code (`Q10_MiniBankingSwing.java`):**
```java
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
```

**Output:**
```text
[Swing Window Opens: Mini Banking Application]
Account: SB100201 | Customer: Avantika Chauhan | Balance: 10000.0
Entered Amount: 2500 -> Click Deposit
JOptionPane Popup: "Deposited Rs. 2500.0 | New Balance: Rs. 12500.0" 
```

---

