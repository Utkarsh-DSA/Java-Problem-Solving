/*
Question:
Write a Java program to calculate an electricity
bill based on the number of units consumed.

Rates:
0-100 units: Rs. 2 per unit
101-200 units: Rs. 3 per unit
Above 200 units: Rs. 5 per unit

Calculate the bill using slab-wise calculation.
*/

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter electricity units: ");
        int units = sc.nextInt();

        double bill;

        if (units < 0) {
            System.out.println("Invalid Units");
        }
        else if (units <= 100) {
            bill = units * 2;
            System.out.println("Electricity Bill: Rs. " + bill);
        }
        else if (units <= 200) {
            bill = (100 * 2) + (units - 100) * 3;
            System.out.println("Electricity Bill: Rs. " + bill);
        }
        else {
            bill = (100 * 2) + (100 * 3)
                   + (units - 200) * 5;
            System.out.println("Electricity Bill: Rs. " + bill);
        }

        sc.close();
    }
}
