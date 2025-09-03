import java.util.Scanner;

/**
 * MultipleOf100
 *
 * This program reads an integer number from the user and determines
 * if it is a multiple of 100 or not.
 *
 * Author: Your Name
 * Date: 2025-09-02
 */
public class MultipleOf100 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input
        System.out.println("Enter an integer number:");
        int number = scanner.nextInt();

        // Process: check if divisible by 100
        if (number % 100 == 0) {
            System.out.println("multiple of 100");
        } else {
            System.out.println("not multiple of 100");
        }

        scanner.close();
    }
}
