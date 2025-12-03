import java.util.Arrays;
class JaggedArraySort {
public static void main(String[] args) {
int[][] jaggedArray = {
{5, 2, 8},
{9, 1},
{4, 7, 6, 3}
};
for (int i = 0; i < jaggedArray.length; i++) {
Arrays.sort(jaggedArray[i]);
}
System.out.println("Sorted Jagged Array:");
for (int[] row : jaggedArray) {
for (int val : row) {
System.out.print(val + " ");
}

System.out.println();
}
}
}