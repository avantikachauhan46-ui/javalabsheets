// Question 28: Create a class WordCounter with a method using local variables to count words in a sentence. Add a class variable language.

public class Q28_WordCounterClass {
    static String language = "English";

    int countWords(String sentence) {
        String trimmed = sentence.trim();
        if (trimmed.isEmpty()) return 0;
        String[] words = trimmed.split("\s+");
        return words.length;
    }

    public static void main(String[] args) {
        Q28_WordCounterClass wc = new Q28_WordCounterClass();
        String text = "Java programming at COER University";
        System.out.println("Language: " + language + " | Word Count: " + wc.countWords(text));
    }
}
