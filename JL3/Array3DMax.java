class Array3DMax {
public static void main(String[] args) {
int[][][] arr = { { { 1, 2 }, { 3, 4 } }, { { 5, 6}, { 7, 8 } } };
int max = arr[0][0][0];
for (int[][] twoD : arr) {
for (int[] oneD : twoD) {
for (int val : oneD) {
if (val > max)
max = val;
}
}
}
System.out.println("Maximum element = " + max);
}
}