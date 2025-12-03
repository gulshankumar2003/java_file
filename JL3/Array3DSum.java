class Array3DSum {
public static void main(String[] args) {
int[][][] arr = { { { 1, 2 }, { 3, 4 } }, { { 5, 6}, { 7, 8 } } };
int sum = 0;
for (int[][] twoD : arr) {
for (int[] oneD : twoD) {
for (int val : oneD) {
sum += val;
}
}
}
System.out.println("Sum of elements = " + sum);
}
}