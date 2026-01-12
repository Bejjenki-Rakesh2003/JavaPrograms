package programs;

import java.util.Scanner;

public class _4Factorial {
    public static long factorial(int num) {
        long fact = 1;
        if (num == 1 || num == 0) return fact;
        for (int i = 1; i <= num; i++) fact *= i;
        return fact;
    }

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a Number: ");
            int num = sc.nextInt();

            if (num < 0) {
                System.err.println("Factorial of Negative Number is Not possible");
                System.exit(0);
            }
            System.out.println("Factorinal of " + num + " is: " + factorial(num));
        }catch (Exception e) {
            System.err.println("Something went Wrong");
        }
    }
}
