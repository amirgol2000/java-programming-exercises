
import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number (n): ");
        int n = scanner.nextInt();

        if (n < 1) {
            System.out.println("Please enter a positive number.");
        } else {
            BigInteger factorial = BigInteger.ONE;
            BigInteger sum = BigInteger.ZERO;

            for (int i = 1; i <= n; i++) {
                factorial = factorial.multiply(BigInteger.valueOf(i));
                sum = sum.add(factorial);
            }

            System.out.println("Sum of factorials from 1 to " + n + ": " + sum);
        }

        scanner.close();
    }
}
