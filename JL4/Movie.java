class Movie {
String name;
String genre;
double rating;
static String industry = "Bollywood";
void display() {
String n = "3 Idiots"; 
String g = "Comedy"; 
double r = 9.0; 
name = n;
genre = g;
rating = r;
System.out.println("Movie: " + name + ", Genre: " + genre + ", Rating: " + rating + ", Industry: " + industry);
}
public static void main(String[] args) {
Movie m = new Movie();
m.display();
}
}