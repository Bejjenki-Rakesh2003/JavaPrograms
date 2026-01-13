package programs;

import java.util.Scanner;

public class _11PrintFactors {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a Number: ");
            int number = sc.nextInt();
            if (number < 1) {
                System.err.println("Please enter Positive Numbers");
                System.exit(0);
            }
            System.out.println("Factors of " + number + " are: ");
            System.out.print("1 ");
            for (int i = 2; i <= number; i++) {
                if (number % i == 0) System.out.print(i + " ");
            }
        } catch (Exception e) {
            System.err.println("Something went wrong");
            e.printStackTrace();
        }
    }
}

