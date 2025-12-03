class Matrix {
    int[][] matrix1 = new int[2][2];
    int[][] matrix2 = new int[2][2];
    static String matrixType = "2x2";

    void addSubtract() {
        int[][] m1 = { {1, 2}, {3, 4} };
        int[][] m2 = { {5, 6}, {7, 8} };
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
        printMatrix("Addition Result:", sum);
        printMatrix("Subtraction Result:", diff);
    }

    void printMatrix(String label, int[][] matrix) {
        System.out.println(label);
        for (int[] row : matrix) {
            System.out.println(row[0] + " " + row[1]);
        }
    }

    public static void main(String[] args) {
        Matrix m = new Matrix();
        m.addSubtract();
    }
}