
// Create a Method to Find LCM of Two Numbers.

public class LCMOfTwoNumbers {

    static int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    static int findLCM(int a, int b) {
        return (a / findGCD(a, b)) * b;
    }

    public static void main(String[] args) {
        System.out.println(findLCM(12, 18));
    }
}
