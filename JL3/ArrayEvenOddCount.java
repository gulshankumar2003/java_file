class ArrayEvenOddCount {
public static void main(String[] args) {
int[] numbers = { 10, 25, 33, 40, 55 };
int evenCount = 0, oddCount = 0;
for (int num : numbers) {
if (num % 2 == 0) {
evenCount++;
} else {
oddCount++;
}
}
System.out.println("Even count = " + evenCount);
System.out.println("Odd count = " + oddCount);
}
}