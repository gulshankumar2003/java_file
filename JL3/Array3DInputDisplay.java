import java.util.Scanner;
class Array3DInputDisplay {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
int[][][] arr = new int[2][2][2];
System.out.println("Enter elements for 2x2x2 array:");
for (int i = 0; i < 2; i++) {
for (int j = 0; j < 2; j++) {
for (int k = 0; k < 2; k++) {
arr[i][j][k] = scanner.nextInt();
}
}
}
System.out.println("Array elements are:");
for (int i = 0; i < 2; i++) {
for (int j = 0; j < 2; j++) {
for (int k = 0; k < 2; k++) {
System.out.print(arr[i][j][k] + " ");
}
System.out.println();
}
System.out.println();
}
}}