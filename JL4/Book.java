class Book {
String title;
String author;
double price;
static String publisher = "Pearson";
void setDetails() {
String t = "Java Basics"; 
String a = "John Smith"; 
double p = 299.99; 
title = t;
author = a;
price = p;
System.out.println("Book: " + title + ", Author: " + author + ", Price: " + price + ", Publisher: " + publisher);
}
public static void main(String[] args) {
Book b = new Book();
b.setDetails();
}
}