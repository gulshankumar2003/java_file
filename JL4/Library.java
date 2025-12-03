class Library {
int booksAvailable;
static String libraryName = "City Library";
void updateOperations() {
int initialBooks = 100; // local variable
int issue = 5;
int returned = 3;
booksAvailable = initialBooks - issue + returned;
System.out.println("Library: " + libraryName + ", Books Available after Issue/Return: " +booksAvailable);
}
public static void main(String[] args) {
Library lib = new Library();
lib.updateOperations();

}
}