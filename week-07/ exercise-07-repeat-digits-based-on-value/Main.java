
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String number = scanner.nextLine();

        System.out.println("Repeated digits:");

        for (int i = 0; i < number.length(); i++) {
            char digitChar = number.charAt(i);

            if (!Character.isDigit(digitChar)) {
                System.out.println("Please enter a non-negative integer.");
                scanner.close();
                return;
            }

            int digit = digitChar - '0';

            for (int j = 0; j < digit; j++) {
                System.out.print(digit);
            }

            if (i < number.length() - 1) {
                System.out.print(" ");
            }
        }

        System.out.println();

        scanner.close();
    }
}
