package programs;

import java.util.Scanner;

public class _10SumOfFactors {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a Number: ");
            int number = sc.nextInt();
            if (number<1) {
                System.err.println("Please enter Positive Numbers");
                System.exit(0);
            }
            System.out.println("Sum of Factors of " + number + " is: " + sumOfFactors(number));
        } catch (Exception e) {
            System.err.println("Something went wrong");
            e.printStackTrace();
        }
    }

    public static int sumOfFactors(int num) {
        int sum = 1;
        for (int i = 2; i <= num; i++) {
            if (num % i == 0) sum += i;
        }
        return sum;
    }
}
