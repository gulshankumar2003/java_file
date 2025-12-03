class ElementFrequency {
public static void main(String[] args) {
int[] numbers = {1, 2, 2, 3, 4, 4, 4, 5};
int[] visited = new int[numbers.length];
for (int i = 0; i < numbers.length; i++) {
if (visited[i] == 1) continue;
int count = 1;
for (int j = i + 1; j < numbers.length; j++) {
if (numbers[i] == numbers[j]) {
count++;
visited[j] = 1;
}
}
System.out.println(numbers[i] + " occurs " + count
+ " times");

}
}
}