class SparseMatrixCheck {
public static void main(String[] args) {
int[][] matrix = {
{0, 0, 3},
{0, 0, 0},
{5, 0, 0}
};
int zeroCount = 0, nonZeroCount = 0;
int rows = matrix.length;
int cols = matrix[0].length;
for (int[] row : matrix) {
for (int val : row) {
if (val == 0) zeroCount++;
else nonZeroCount++;
}
}
if (zeroCount > nonZeroCount)
System.out.println("Matrix is a Sparse Matrix.");
else
System.out.println("Matrix is NOT a Sparse Matrix.");
}
}