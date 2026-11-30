// Question 3: Find the sum of even and odd digits of a number.

public class EvenOddDigitSum {
    public static void main(String[] args) {

        int n = 123456;

        int evenSum = 0;
        int oddSum = 0;

        while (n > 0) {
            int digit = n % 10;

            if (digit % 2 == 0) {
                evenSum = evenSum + digit;
            } else {
                oddSum = oddSum + digit;
            }

            n = n / 10;
        }

        System.out.println("Even Digit Sum = " + evenSum);
        System.out.println("Odd Digit Sum = " + oddSum);
    }
}
