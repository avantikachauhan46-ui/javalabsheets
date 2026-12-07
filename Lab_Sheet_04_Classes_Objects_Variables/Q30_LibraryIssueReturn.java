// Question 30: Create a class Library with fields booksAvailable, and a class variable libraryName. Use local variables to update issue and return operations.

public class Q30_LibraryIssueReturn {
    int booksAvailable;
    static String libraryName = "COER Central Library";

    Q30_LibraryIssueReturn(int initial) { this.booksAvailable = initial; }

    void issueBooks(int count) {
        int updated = booksAvailable - count;
        if (updated >= 0) {
            booksAvailable = updated;
            System.out.println(libraryName + " | Issued: " + count + " | Available: " + booksAvailable);
        }
    }

    void returnBooks(int count) {
        int updated = booksAvailable + count;
        booksAvailable = updated;
        System.out.println(libraryName + " | Returned: " + count + " | Available: " + booksAvailable);
    }

    public static void main(String[] args) {
        Q30_LibraryIssueReturn lib = new Q30_LibraryIssueReturn(50);
        lib.issueBooks(5);
        lib.returnBooks(2);
    }
}
