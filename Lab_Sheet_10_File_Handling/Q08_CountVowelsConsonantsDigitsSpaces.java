// Question 8: Read input.txt and count vowels, consonants, digits, and spaces.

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
