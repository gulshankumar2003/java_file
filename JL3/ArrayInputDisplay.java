import java.util.Scanner;
class ArrayInputDisplay {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
int[] numbers = new int[5];
// Input
System.out.println("Enter 5 integers:");
for (int i = 0; i < numbers.length; i++) {
numbers[i] = scanner.nextInt();
}
// Display
System.out.println("You entered:");
for (int num : numbers) {
System.out.print(num + " ");
}
}
}