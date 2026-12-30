
// Create a Method to Find GCD of Two Numbers.

public class GCDOfTwoNumbers {

    static int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public static void main(String[] args) {
        System.out.println(findGCD(12, 18));
    }
}
