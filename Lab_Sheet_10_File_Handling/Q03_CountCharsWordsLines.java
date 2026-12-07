// Question 3: Create a text file named data.txt and write a Java program to calculate the number of lines, words, and characters.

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
