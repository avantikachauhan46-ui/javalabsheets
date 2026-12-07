// Question 5: Write a Java program to copy the contents of source.txt into backup.txt.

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
