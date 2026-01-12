package programs;

import java.util.Scanner;

public class _6PrimeOrNot {
    public static boolean isPrime(int num) {
        if(num==1)  return false;
        for (int i = 2; i < (int) Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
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
            if (isPrime(num)) System.out.println(num + " is a Prime Number");
            else System.out.println(num + " is NOT a Prime Number");
        } catch (Exception e) {
            System.err.println("Something went Wrong");
        }
    }
}
