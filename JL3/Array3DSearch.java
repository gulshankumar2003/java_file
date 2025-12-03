class Array3DSearch {
public static void main(String[] args) {
int[][][] arr = { { { 1, 2 }, { 3, 4 } }, { { 5, 6}, { 7, 8 } } };
int target = 6;
boolean found = false;
for (int i = 0; i < arr.length; i++) {
for (int j = 0; j < arr[i].length; j++) {
for (int k = 0; k < arr[i][j].length; k++)
{
if (arr[i][j][k] == target) {
System.out.println("Found at position: (" + i + "," + j + "," + k + ")");
found = true;
}
}
}
}
if (!found)
System.out.println("Element not found");
}
}