package programs;

import java.util.Scanner;

public class _16SqureOfNumber {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a Number: ");
            int number = sc.nextInt();
            System.out.print("Square of "+number+" is: "+(int)Math.pow(number,2));
        } catch (Exception e) {
            System.err.println("Something went wrong");
            e.printStackTrace();
        }
    }
}
