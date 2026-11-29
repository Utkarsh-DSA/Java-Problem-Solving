// Question: Write a Java program to convert a Decimal Number into Binary without using built-in conversion methods.

public class DecimalToBinary {
    public static void main(String[] args) {

        int num = 25;
        int original = num;

        int binary = 0;
        int place = 1;

        while (num > 0) {

            int remainder = num % 2;

            binary = binary + remainder * place;

            place = place * 10;

            num = num / 2;
        }

        System.out.println("Decimal: " + original);
        System.out.println("Binary: " + binary);
    }
}
