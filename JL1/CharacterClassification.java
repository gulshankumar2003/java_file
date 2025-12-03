public class CharacterClassification {
public static void main(String[] args) {
char ch = '#';
if (ch >= '0' && ch <= '9')
System.out.println(ch + " is a Digit");
else if (ch >= 'A' && ch <= 'Z')
System.out.println(ch + " is an Uppercase Letter");
else if (ch >= 'a' && ch <= 'z')
System.out.println(ch + " is a Lowercase Letter");
else
System.out.println(ch + " is a Special Character");
}
}