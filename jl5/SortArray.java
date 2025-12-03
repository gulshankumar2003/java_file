import java.util.Arrays;
import java.util.Scanner;

public class SortArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Input how many numbers
        System.out.print("Enter how many values you want: ");
        int n = sc.nextInt();
        int  arr []= new int[n];

        // Step 2: Input values
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Step 3: Ask sorting order
        System.out.print("Do you want to sort in Ascending or Descending order? (A/D): ");
        char choice = sc.next().toUpperCase().charAt(0);

        // Step 4: Sort the array
        Arrays.sort(arr);

        // Step 5: Print according to choice
        if (choice == 'A') {
            System.out.println("Sorted in Ascending Order:");
            for (int num : arr) {
                System.out.print(num + " ");
            }
        } else if (choice == 'D') {
            System.out.println("Sorted in Descending Order:");
            for (int i = arr.length - 1; i >= 0; i--) {
                System.out.print(arr[i] + " ");
            }
        } else {
            System.out.println("Invalid choice! Please enter A or D.");
        }

        sc.close();
    }
}
