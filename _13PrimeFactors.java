package programs;

import java.util.Scanner;

public class _13PrimeFactors {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a Number: ");
            int number = sc.nextInt();
            if (number < 1) {
                System.err.println("Please enter Positive Numbers");
                System.exit(0);
            } else if (number == 1) {
                System.out.print("No Prime factors for 1");
                /*
                    1 divides all numbers so 1 is factor of all numbers
                    but 1 is not prime nor composite
                 */
                System.exit(0);
            }
            System.out.println("Prime Factors of " + number + " are: ");
            for (int i = 2; i <= number; i++) {
                if ((number % i == 0) && (_6PrimeOrNot.isPrime(i))) { //uses already written method
                    System.out.print(i + " ");
                }
            }
        } catch (Exception e) {
            System.err.println("Something went wrong");
            e.printStackTrace();
        }
    }
}
