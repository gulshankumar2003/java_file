class RotateArrayLeft {
public static void main(String[] args) {
int[] numbers = {10, 20, 30, 40, 50};
int firstElement = numbers[0];
for (int i = 0; i < numbers.length - 1; i++) {
numbers[i] = numbers[i + 1];
}
numbers[numbers.length - 1] = firstElement;
System.out.print("Array after left rotation: ");
for (int num : numbers) {
System.out.print(num + " ");
}
}
}