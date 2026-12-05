// Write a Java program to calculate the sum
// of the first N natural numbers using a loop.
// Example: Input = 5
// Output = 15

import java.util.Scanner;

public class sumOfNaturalNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }

        System.out.println("Sum = " + sum);
    }
}
