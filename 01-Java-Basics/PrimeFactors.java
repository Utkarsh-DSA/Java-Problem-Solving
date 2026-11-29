// Question: Write a Java program to find all the Prime Factors of a given number.

public class PrimeFactors {
    public static void main(String[] args) {

        int num = 60;

        System.out.print("Prime Factors: ");

        for (int i = 2; i <= num; i++) {

            while (num % i == 0) {

                System.out.print(i + " ");

                num = num / i;
            }
        }
    }
}
