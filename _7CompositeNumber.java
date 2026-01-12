package programs;

import java.util.Scanner;

public class _7CompositeNumber {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in);) {
            System.out.println("Enter a Number: ");
            int num = sc.nextInt();
            if (num == 1) {
                System.out.println(num + " is Not Prime nor Composite");
                System.exit(0);
            }
            if (num < 1) {
                System.err.println("Please enter a Positive Number");
                System.exit(0);
            }
            //main code
            if (!(_6PrimeOrNot.isPrime(num))) System.out.println(num + " is a Composite Number");
            else System.out.println(num + " is NOT a Composite Number");
        } catch (Exception e) {
            System.err.println("Something went Wrong");
        }
    }
}
