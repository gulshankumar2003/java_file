class Book {
String title;
static int countBooks = 0;
Book(String t) {
title = t;
countBooks++;
}
void show() {
System.out.println("Book Title: " + title);
}
public static void main(String[] args) {
Book b1 = new Book("Java Programming");
Book b2 = new Book("Python Basics");
b1.show();
b2.show();
System.out.println("Total Books: " + countBooks);
}
}