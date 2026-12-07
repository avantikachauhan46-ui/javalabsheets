// Question 6: Create notes.txt, accept a word from the user, and display whether the word is found and how many times it occurs.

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
