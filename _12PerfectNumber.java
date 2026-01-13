package programs;

import java.util.Scanner;

public class _12PerfectNumber {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a Number: ");
            int number = sc.nextInt();
            if (number < 1) {
                System.err.println("Please enter Positive Numbers");
                System.exit(0);
            }
            if(number*2==(_10SumOfFactors.sumOfFactors(number))) //uses already written method
                System.out.println(number+"  is a Perfect Number");
            else
                System.out.println(number+"  is Not a Perfect Number");
        } catch (Exception e) {
            System.err.println("Something went wrong");
            e.printStackTrace();
        }
    }
}

/*
    The sum of all factors of a number must equal to that double to that number
    Every number is a factor of that Number so we must add that number also
    if that number is excluded the sum is equal to that number

    There are only three perfect numbers from 1 to 1000
    They are 6, 28, 496
 */