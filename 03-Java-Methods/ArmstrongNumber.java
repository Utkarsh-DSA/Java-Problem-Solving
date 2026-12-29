// Create a Method to Check Armstrong Number.

import java.util.Scanner;

public class ArmstrongNumber {

    static void checkArmstrong(int num) {

        int original = num;
        int temp = num;
        int count = 0;
        int sum = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, count);
            temp = temp / 10;
        }

        if (original == sum) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        checkArmstrong(num);
    }
}