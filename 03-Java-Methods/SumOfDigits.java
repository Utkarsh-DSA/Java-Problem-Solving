
// Create a Method to Find the Sum of Digits.

public class SumOfDigits {

    static int sumOfDigits(int num) {
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum = sum + digit;
            num = num / 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumOfDigits(12345));
    }
}
