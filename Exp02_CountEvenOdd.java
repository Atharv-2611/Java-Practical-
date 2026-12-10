import java.util.InputMismatchException;
import java.util.Scanner;

public class Exp02_CountEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter the size of array: ");
            int n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Array size must be greater than zero.");
                sc.close();
                return;
            }

            int[] arr = new int[n];
            int even = 0;
            int odd = 0;

            System.out.println("Enter " + n + " integer elements:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            for (int i = 0; i < arr.length; i++) {
                if (arr[i] % 2 == 0) {
                    System.out.println(arr[i] + " is even");
                    even++;
                } else {
                    System.out.println(arr[i] + " is odd");
                    odd++;
                }
            }

            System.out.println("Total Even: " + even);
            System.out.println("Total Odd: " + odd);
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}
