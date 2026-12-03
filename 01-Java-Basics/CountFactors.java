// Question: Write a Java program to count the total
// number of factors of a given positive integer.

import java.util.Scanner;
public class CountFactors {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int count = 0;
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }

        System.out.println("Total factors = " + count);
    }
}
