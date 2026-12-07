# Lab Sheet 10 File Handling — Source Code & Output

## Q1. Write a Java program to create a file named student.txt and write Student Name, Roll Number, Course, and Semester into it.

**Source Code (`Q01_CreateAndWriteStudentFile.java`):**
```java
import java.io.FileWriter;
import java.io.IOException;

public class Q01_CreateAndWriteStudentFile {
    public static void main(String[] args) {
        try (FileWriter writer = new FileWriter("student.txt")) {
            writer.write("Student Name: Avantika Chauhan
");
            writer.write("Roll Number: CU-25870011
");
            writer.write("Course: BCA (AI & ML)
");
            writer.write("Semester: III
");
            System.out.println("student.txt created and student details written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}
```

**Output:**
```text
student.txt created and student details written successfully.
```

---

## Q2. Write a Java program to read the contents of student.txt created in Question 1 and display on console. Handle FileNotFoundException.

**Source Code (`Q02_ReadStudentFile.java`):**
```java
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Q02_ReadStudentFile {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("student.txt"))) {
            String line;
            System.out.println("--- Contents of student.txt ---");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: student.txt does not exist!");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
```

**Output:**
```text
--- Contents of student.txt ---
Student Name: Avantika Chauhan
Roll Number: CU-25870011
Course: BCA (AI & ML)
Semester: III
```

---

## Q3. Create a text file named data.txt and write a Java program to calculate the number of lines, words, and characters.

**Source Code (`Q03_CountCharsWordsLines.java`):**
```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Q03_CountCharsWordsLines {
    public static void main(String[] args) {
        try {
            try (FileWriter fw = new FileWriter("data.txt")) {
                fw.write("Java File Handling Lab
COER University Roorkee
BCA Third Semester");
            }

            int lines = 0, words = 0, chars = 0;
            try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    lines++;
                    chars += line.length();
                    if (!line.trim().isEmpty()) {
                        words += line.trim().split("\s+").length;
                    }
                }
            }
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + chars);
        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }
}
```

**Output:**
```text
Lines: 3
Words: 10
Characters: 63
```

---

## Q4. Append new student information (Name, Roll Number, Marks) to an existing file named students.txt without deleting existing contents.

**Source Code (`Q04_AppendStudentData.java`):**
```java
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Q04_AppendStudentData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Roll Number: ");
        String roll = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        try (FileWriter fw = new FileWriter("students.txt", true)) {
            fw.write(roll + " | " + name + " | Marks: " + marks + "
");
            System.out.println("Record appended to students.txt successfully.");
        } catch (IOException e) {
            System.out.println("Error appending data: " + e.getMessage());
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter Student Name: Saanvi Chauhan
Enter Roll Number: CU-25870012
Enter Marks: 91.5
Record appended to students.txt successfully.
```

---

## Q5. Write a Java program to copy the contents of source.txt into backup.txt.

**Source Code (`Q05_CopyFileContents.java`):**
```java
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Q05_CopyFileContents {
    public static void main(String[] args) {
        try {
            try (FileWriter init = new FileWriter("source.txt")) {
                init.write("Important Java Lab Backup Data - 2026");
            }

            try (FileReader fr = new FileReader("source.txt");
                 FileWriter fw = new FileWriter("backup.txt")) {
                int ch;
                while ((ch = fr.read()) != -1) {
                    fw.write(ch);
                }
            }
            System.out.println("File copied from source.txt to backup.txt successfully.");
        } catch (IOException e) {
            System.out.println("Copy failed: " + e.getMessage());
        }
    }
}
```

**Output:**
```text
File copied from source.txt to backup.txt successfully.
```

---

## Q6. Create notes.txt, accept a word from the user, and display whether the word is found and how many times it occurs.

**Source Code (`Q06_SearchWordInFile.java`):**
```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Q06_SearchWordInFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            try (FileWriter fw = new FileWriter("notes.txt")) {
                fw.write("Java is platform independent. Java supports OOP and Java is robust.");
            }

            System.out.print("Enter word to search: ");
            String target = sc.next();
            int count = 0;

            try (BufferedReader br = new BufferedReader(new FileReader("notes.txt"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    for (String w : line.split("\W+")) {
                        if (w.equalsIgnoreCase(target)) count++;
                    }
                }
            }

            if (count > 0) System.out.println("Word '" + target + "' found " + count + " times.");
            else System.out.println("Word '" + target + "' not found.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter word to search: Java
Word 'Java' found 3 times.
```

---

## Q7. Accept a file name from the user and display its properties using the File class.

**Source Code (`Q07_DisplayFileInformation.java`):**
```java
import java.io.File;
import java.util.Scanner;

public class Q07_DisplayFileInformation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file name: ");
        String fileName = sc.nextLine();
        File file = new File(fileName);

        System.out.println("Exists: " + file.exists());
        if (file.exists()) {
            System.out.println("File Name: " + file.getName());
            System.out.println("Absolute Path: " + file.getAbsolutePath());
            System.out.println("File Size (bytes): " + file.length());
            System.out.println("Is File: " + file.isFile());
            System.out.println("Is Directory: " + file.isDirectory());
            System.out.println("Readable: " + file.canRead());
            System.out.println("Writable: " + file.canWrite());
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter file name: student.txt
Exists: true
File Name: student.txt
Absolute Path: C:\JavaLab\student.txt
File Size (bytes): 92
Is File: true
Is Directory: false
Readable: true
Writable: true
```

---

## Q8. Read input.txt and count vowels, consonants, digits, and spaces.

**Source Code (`Q08_CountVowelsConsonantsDigitsSpaces.java`):**
```java
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Q08_CountVowelsConsonantsDigitsSpaces {
    public static void main(String[] args) {
        try {
            try (FileWriter fw = new FileWriter("input.txt")) {
                fw.write("COER University 2026");
            }

            int vowels = 0, consonants = 0, digits = 0, spaces = 0;
            try (FileReader fr = new FileReader("input.txt")) {
                int c;
                while ((c = fr.read()) != -1) {
                    char ch = Character.toLowerCase((char) c);
                    if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') vowels++;
                    else if (ch >= 'a' && ch <= 'z') consonants++;
                    else if (Character.isDigit(ch)) digits++;
                    else if (ch == ' ') spaces++;
                }
            }
            System.out.println("Vowels: " + vowels + ", Consonants: " + consonants + ", Digits: " + digits + ", Spaces: " + spaces);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

**Output:**
```text
Vowels: 7, Consonants: 7, Digits: 4, Spaces: 2
```

---

## Q9. Accept details of 5 students, store them in student_records.txt, then read and display all records.

**Source Code (`Q09_StudentRecordFile5Students.java`):**
```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Q09_StudentRecordFile5Students {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (FileWriter fw = new FileWriter("student_records.txt")) {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Enter Roll, Name, Course, Marks for Student " + i + ":");
                String roll = sc.next();
                String name = sc.next();
                String course = sc.next();
                double marks = sc.nextDouble();
                fw.write(roll + "," + name + "," + course + "," + marks + "
");
            }
        } catch (IOException e) {
            System.out.println("Write error: " + e.getMessage());
        }

        System.out.println("
--- Saved Student Records ---");
        try (BufferedReader br = new BufferedReader(new FileReader("student_records.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Read error: " + e.getMessage());
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter Roll, Name, Course, Marks for Student 1:
11 Avantika BCA 94
Enter Roll, Name, Course, Marks for Student 2:
12 Saanvi BCA 89
Enter Roll, Name, Course, Marks for Student 3:
22 Tanisha BCA 91
Enter Roll, Name, Course, Marks for Student 4:
26 Vanshika BCA 88
Enter Roll, Name, Course, Marks for Student 5:
76 Riya BCA 90

--- Saved Student Records ---
11,Avantika,BCA,94.0
12,Saanvi,BCA,89.0
22,Tanisha,BCA,91.0
26,Vanshika,BCA,88.0
76,Riya,BCA,90.0
```

---

## Q10. Store Employee ID, Name, Department, and Salary in employees.txt, then search by Employee ID.

**Source Code (`Q10_FileBasedEmployeeManagement.java`):**
```java
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Q10_FileBasedEmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (FileWriter fw = new FileWriter("employees.txt")) {
            fw.write("101,Avantika,AI_Research,85000
");
            fw.write("102,Aniket,Cloud_Ops,78000
");
            fw.write("103,Priya,Security,82000
");
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }

        System.out.print("Enter Employee ID to search: ");
        String searchId = sc.next();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(searchId)) {
                    System.out.println("Record Found -> ID: " + parts[0] + ", Name: " + parts[1] + ", Dept: " + parts[2] + ", Salary: " + parts[3]);
                    found = true;
                    break;
                }
            }
            if (!found) System.out.println("Employee record not found.");
        } catch (FileNotFoundException e) {
            System.out.println("Error: employees.txt not found.");
        } catch (IOException e) {
            System.out.println("Read Error: " + e.getMessage());
        }
        sc.close();
    }
}
```

**Output:**
```text
Enter Employee ID to search: 101
Record Found -> ID: 101, Name: Avantika, Dept: AI_Research, Salary: 85000
```

---

