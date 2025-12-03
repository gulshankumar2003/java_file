class Array3DPosNegCount {
public static void main(String[] args) {
int[][][] arr = { { { 1, -2 }, { -3, 4 } }, { { -5, 6 }, { -7, 8 } } };
int positiveCount = 0, negativeCount = 0;
for (int[][] twoD : arr) {
for (int[] oneD : twoD) {
for (int val : oneD) {
if (val >= 0)
positiveCount++;
else
negativeCount++;
}

}
}
System.out.println("Positive count = " +
positiveCount);
System.out.println("Negative count = " +
negativeCount);
}
}