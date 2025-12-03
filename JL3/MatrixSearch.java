class MatrixSearch {
public static void main(String[] args) {
int[][] matrix = {
{10, 20, 30},
{40, 50, 60},
{70, 80, 90}
};
int searchElement = 50;
boolean found = false;

for (int i = 0; i < matrix.length; i++) {
for (int j = 0; j < matrix[i].length; j++) {
if (matrix[i][j] == searchElement) {
System.out.println("Element " +searchElement +" found at Row " + i + " Column " +j);
found = true;
}
}
}
if (!found) {
System.out.println("Element not found.");
}
}
}