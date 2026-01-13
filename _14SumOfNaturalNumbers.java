package programs;

import java.util.Scanner;

public class _14SumOfNaturalNumbers {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a Number: ");
            int number = sc.nextInt();
            if (number < 1) {
                System.err.println("Please enter a Natural Numbers");
                System.exit(0);
            }
            int sum = (number *(number+1))/2;
            System.out.print("Sum of First "+number+" Natural Numbers: "+sum);
        } catch (Exception e) {
            System.err.println("Something went wrong");
            e.printStackTrace();
        }
    }
}

/*
        //alternative method we can use while and for also but
        the complexity is more compare to this
        sumOfFirstNatutalNumbers = (n*(n+1))/2;
        if formula
        int sum=0;
        for(int i = 1; i<=number;i++) {
            sum+=i;
        }
        System.out.println(sum);
 */