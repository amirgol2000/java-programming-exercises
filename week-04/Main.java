
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double sum = 0;
        int count = 0;

        while (true) {
            System.out.print("Enter a number (negative number to stop): ");
            double number = scanner.nextDouble();

            if (number < 0) {
                break;
            }

            if (number > 0) {
                sum += number;
                count++;
            }
        }

        if (count > 0) {
            double average = sum / count;
            System.out.println("Average of positive numbers: " + average);
        } else {
            System.out.println("No positive numbers were entered.");
        }

        scanner.close();
    }
}
