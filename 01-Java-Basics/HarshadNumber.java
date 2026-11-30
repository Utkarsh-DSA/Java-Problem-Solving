// Question 2: Check whether a number is a Harshad Number or not.

public class HarshadNumber {
    public static void main(String[] args) {

        int n = 18;
        int temp = n;
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + digit;
            temp = temp / 10;
        }

        if (n > 0 && n % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }
    }
}
