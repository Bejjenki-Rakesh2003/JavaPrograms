package programs;

import java.util.Scanner;

public class _3EvenOdd {
    public static boolean isEvenOdd(int num) {
        if (num % 2 == 0) return true;
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int num = sc.nextInt();
        if (isEvenOdd(num)) System.out.println(num + " is an Even Number");
        else System.out.println(num + " is an Odd Number");
    }
}
