/*
Question:
Write a Java program to input three angles
and check whether they can form a valid triangle.

Conditions:
1. All three angles must be greater than 0.
2. The sum of all three angles must be 180 degrees.
*/

import java.util.Scanner;

public class TriangleAngles {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first angle: ");
        int a = sc.nextInt();

        System.out.print("Enter second angle: ");
        int b = sc.nextInt();

        System.out.print("Enter third angle: ");
        int c = sc.nextInt();

        if (a > 0 && b > 0 && c > 0
                && a + b + c == 180) {
            System.out.println("Valid Triangle");
        }
        else {
            System.out.println("Invalid Triangle");
        }

        sc.close();
    }
}
