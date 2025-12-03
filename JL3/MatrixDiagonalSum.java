class MatrixDiagonalSum {
public static void main(String[] args) {
int[][] matrix = {
{1, 2, 3},
{4, 5, 6},
{7, 8, 9}
};
int n = matrix.length;
int mainDiagonal = 0, secondaryDiagonal = 0;
for (int i = 0; i < n; i++) {
mainDiagonal += matrix[i][i];
secondaryDiagonal += matrix[i][n - 1 - i];
}
System.out.println("Main diagonal sum = " +mainDiagonal);
System.out.println("Secondary diagonal sum = " +secondaryDiagonal);
}
}