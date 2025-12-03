class SecondLargestElement {
public static void main(String[] args) {
int[] numbers = {15, 3, 27, 12, 27, 9};
int firstLargest = Integer.MIN_VALUE;
int secondLargest = Integer.MIN_VALUE;
for (int num : numbers) {
if (num > firstLargest) {
secondLargest = firstLargest;
firstLargest = num;
} else if (num > secondLargest && num !=
firstLargest) {
secondLargest = num;
}
}
System.out.println("Second largest element: " +
secondLargest);
}
}