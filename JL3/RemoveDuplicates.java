class RemoveDuplicates {
public static void main(String[] args) {
int[] numbers = {1, 2, 2, 3, 4, 4, 5};
int length = numbers.length;
for (int i = 0; i < length; i++) {
for (int j = i + 1; j < length; j++) {
if (numbers[i] == numbers[j]) {
for (int k = j; k < length - 1; k++) {
numbers[k] = numbers[k + 1];
}

length--;
j--;
}
}
}
System.out.print("Array after removing duplicates: ");
for (int i = 0; i < length; i++) {
System.out.print(numbers[i] + " ");
}
}
}