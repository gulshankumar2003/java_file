import java.util.Scanner;
class MatrixInputDisplay {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
int[][] matrix = new int[3][3];
System.out.println("Enter 3x3 matrix:");
for (int i = 0; i < 3; i++) {
for (int j = 0; j < 3; j++) {
matrix[i][j] = scanner.nextInt();
}
}
System.out.println("Matrix is:");
for (int[] row : matrix) {

for (int val : row) {
System.out.print(val + " ");
}
System.out.println();
}
}}