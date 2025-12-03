class Book {
    Book() {
        System.out.println("Book constructor with no parameters.");
    }

    Book(String title, String author) {
        System.out.println("Book constructor with parameters: " + title + ", " + author);
    }
}

class Magazine extends Book {
    Magazine() {
        super(); // Calls no-parameter constructor of Book
        System.out.println("Magazine constructor calling no-param Book constructor.");
    }

    Magazine(String title, String author) {
        super(title, author); // Calls parameterized constructor of Book
        System.out.println("Magazine constructor calling parameterized Book constructor.");
    }
}

public class Q7 {
    public static void main(String[] args) {
        new Magazine();
        System.out.println("---");
        new Magazine("Tech Weekly", "John Smith");
    }
}