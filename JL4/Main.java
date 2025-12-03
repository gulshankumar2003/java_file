class Matrix {
int[][] matrix1 = new int[2][2];
int[][] matrix2 = new int[2][2];
static String matrixType = "2x2";
void addSubtract() {
int[][] m1 = { {1, 2}, {3, 4} }; // local variable
int[][] m2 = { {5, 6}, {7, 8} }; // local variable
matrix1 = m1;
matrix2 = m2;
int[][] sum = new int[2][2];
int[][] diff = new int[2][2];
for (int i = 0; i < 2; i++) {
for (int j = 0; j < 2; j++) {
sum[i][j] = matrix1[i][j] + matrix2[i][j];
diff[i][j] = matrix1[i][j] - matrix2[i][j];
}
}
System.out.println("Matrix Type: " + matrixType);
System.out.println("Addition Result: ");
for (int[] row : sum) 
System.out.println(row[0] + " " + row[1]);
System.out.println("Subtraction Result: ");
for (int[] row : diff) System.out.println(row[0] + " " + row[1]);
}
class Main{
public static void main(String[] args) {
Matrix m = new Matrix();
m.addSubtract();
}
}
}